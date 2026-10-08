package com.game.ui;

import com.game.domain.Consumable;
import com.game.domain.Enemy;
import com.game.domain.Hero;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class FightingGame {
    

    //启动游戏
    public void startGame(String username) {
        System.out.println("+----------------------------------+");
        System.out.println("     🎮🎮欢迎 " + username + " 登录🎮🎮");
        System.out.println("+----------------------------------+");


        //创建玩家角色（名称+属性分配）
        Hero player = createHero(username);
        System.out.println("您的角色创建成功！");
        System.out.println("✨初始属性为：" + player.show());
        System.out.println("✨拥有的技能：" + player.showSkill());

        //创建多个敌人角色（含 MP 设定）
        //name       HP   MP   ATK   DEF   skill
        //初级战士     80   50   15    10    猛击（150%伤害，耗15蓝）
        //敏捷刺客     60   60   20    5     巡风链刃（两段攻击，耗20蓝）
        //重装坦克     120  40   10    20    铁甲重御（防御姿态，耗10蓝）
        //神秘法师     70   80   25    8     火球术（180%伤害，耗25蓝）
        ArrayList<Enemy> enemyList = new ArrayList<>();
        enemyList.add(new Enemy("初级战士", 80, 50, 15, 10, "猛击"));
        enemyList.add(new Enemy("敏捷刺客", 60, 60, 20, 5, "巡风链刃"));
        enemyList.add(new Enemy("重装坦克", 120, 40, 10, 20, "铁甲重御"));
        enemyList.add(new Enemy("神秘法师", 70, 80, 25, 8, "火球术"));

        //准备战斗
        int count = 1; //记录当前是第几场战斗
        int wins = 0;  //记录累计胜场
        //依次跟多个敌人战斗，直至我方生命值为0
        while (player.isAlive()) {

            // 第二场起，敌人全体属性递增：HP+10、ATK+3、DEF+2，并重置防御状态
            if (count > 1) {
                for (int i = 0; i < enemyList.size(); i++) {
                    Enemy c = enemyList.get(i);
                    //敌人每场属性HP+10,ATK+3,DEF+2
                    c.maxHP += 10;
                    c.HP = c.maxHP;
                    c.maxMP += 5;
                    c.MP = c.maxMP;
                    c.attack += 3;
                    c.defense += 2;
                    //每场战斗之前如果有减伤的buff，我们需要清空
                    c.defending = false;
                }
            }
            //随机选择敌人
            Random random = new Random();
            int index = random.nextInt(enemyList.size());
            Enemy enemy = enemyList.get(index);
            System.out.println(enemy.show());

            //开始战斗
            System.out.println("==================================================================");
            System.out.println("⚔️第" + count + "场战斗开始！ 对手：" + enemy.name);
            int round = 1; //当前敌人的第几回合

            //回合制战斗：双方都存活时持续循环
            while (player.isAlive() && enemy.isAlive()) {
                System.out.println("==================================================================");
                System.out.println("⚔️第" + count + "场战斗，第" + round + "回合！");

                //每回合有30%的概率获得一件可消耗品（0 1 2 命中，3 4 5 6 7 8 9 未命中）
                if (random.nextInt(10) < 3) {
                    Consumable c = Consumable.gainRandom();
                    System.out.println("🎁 幸运！你获得了一件消耗品：" + c.getName() + "（回复" + c.getNumber() + "点血量），已存入背包！");
                }

                //打印敌我双方血条 + 蓝条
                System.out.println(printStatusBar(player.name, player.HP, player.maxHP, player.MP, player.maxMP));
                System.out.println(printStatusBar(enemy.name, enemy.HP, enemy.maxHP, enemy.MP, enemy.maxMP));

               /*玩家回合：选择行动（1.普通攻击 2.强力一击 3.生命汲取）*/
                playerTurn(player, enemy);
                //判断敌人是否被击败（判断敌方血量是否为0）
                if (!enemy.isAlive()) {
                    System.out.println(" \uD83C\uDF89 你击败了" + enemy.name + "！");
                    //我方胜利，连胜的计数器自增一次
                    wins++;
                    //结束循环，下方的代码不需要再运行
                    break;
                }

                //敌人回合：50% 普通攻击 / 50% 技能攻击（技能耗蓝，蓝量不足降级）
                enemyTurn(enemy, player);
                //判断我方是否被击败（判断我方血量是否为0）
                if (!player.isAlive()) {
                    System.out.println(" 💀 你被击败了！");
                    //敌人胜利，随机抽取一句嘲讽话术
                    System.out.println("👹 " + enemy.name + "嘲讽道：「" + randomTaunt() + "」");
                }
                //如果玩家没有被击败，继续战斗
                round++;

            }

            //跟一个敌人战斗结束后，玩家胜利（继续战斗） 玩家失败（游戏停止）
            if (player.isAlive()) {
                //恢复玩家血量:20~40
                Random r = new Random();
                int healHP = r.nextInt(20, 41);
                player.heal(healHP);
                int healMP = (int) (player.maxMP * 0.3);
                player.recoverMP(healMP);
                System.out.println("♥️" + player.name + "恢复了" + healHP + "点血量！");
                System.out.println("💧" + player.name + "恢复了" + healMP + "点蓝量！");
                System.out.println("🏆当前胜场：" + wins);
            }
            //每胜利3场，人物属性提升
            if (wins > 0 && wins % 3 == 0 && player.isAlive()) {
                System.out.println(" 🎉 恭喜" + player.name + "属性提升！");
                //提升最大生命值
                player.maxHP += 30;
                //提升攻击力
                player.attack += 5;
                //提升防御力
                player.defense += 3;
                //提示
                System.out.println("♥️" + player.name + "的最大生命值提升了30点！");
                System.out.println("⚔️" + player.name + "的攻击力提升了5点！");
                System.out.println("🛡️" + player.name + "的防御力提升了3点！");
                //展示当前属性
                System.out.println("📊" + player.name + "当前属性：" + player.show());
            }
            //询问玩家是否继续
            if (player.isAlive()) {
                Scanner scanner = new Scanner(System.in);
                System.out.println("是否继续游戏？(y/n)");
                String chooce = scanner.nextLine();
                if (chooce.equalsIgnoreCase("n")) {
                    System.out.println("游戏结束，感谢游玩！");
                    break;
                }else if (chooce.equalsIgnoreCase("y")){
                    System.out.println("继续游戏！");
                    count++;
                    continue;//循环继续，开始跟下一个敌人进行战斗
                }else {
                    System.out.println("无效输入，默认继续游戏！");
                    count++;
                    continue;//循环继续，开始跟下一个敌人进行战斗
                }
            }
        }
        //游戏的最终结算
        System.out.println("==================================================================");
        System.out.println("游戏结束，感谢游玩！");
        System.out.println("🏆" + player.name + "最终胜场：" + wins);
        //停止虚拟机
        System.exit(0);
    }

    //敌人回合：50% 普通攻击 / 50% 技能攻击
    //技能消耗蓝量，蓝量不足时自动降级为普通攻击
    //每个技能的蓝耗：猛击15、巡风链刃20、铁甲重御10、火球术25
    private void enemyTurn(Enemy enemy, Hero player) {
        System.out.println("⚔\uFE0F " + enemy.name + "的回合 ⚔\uFE0F");
        //计算当前是普通攻击（50%）还是技能攻击（50%）
        String action =  "普通攻击";
        //计算几率
        Random r = new Random();
        int chance = r.nextInt(10);//0 1 2 3 4(普通攻击)  5 6 7 8 9（技能攻击）
        if (chance < 5) {
            action = "普通攻击";
        } else {
            action = enemy.skill;
            int skillCost = 0;
            switch (action) {
                case "猛击": skillCost = 15; break;
                case "巡风链刃": skillCost = 20; break;
                case "铁甲重御": skillCost = 10; break;
                case "火球术": skillCost = 25; break;
            }
            //蓝量不够 → 降级为普通攻击
            if (!enemy.spendMP(skillCost)) {
                System.out.println(enemy.name + "蓝量不足，无法释放" + action + "！降级为普通攻击");
                action = "普通攻击";
            }
        }

        switch (action) {
            case "普通攻击":
                System.out.println("敌人采取了普通攻击");
                int damage1 = calculateDamage(enemy.attack, player.defense);
                //提示
                System.out.println("\uD83D\uDCA5" + enemy.name + "对" + player.name + "使用普通攻击" + "造成了" + damage1 + "点伤害！");
                //我方扣血
                player.takeDamage(damage1);
                break;
            case "猛击":
                System.out.println("敌人采取了猛击");
                int damage2 = calculateDamage((int) (enemy.attack * 1.5), player.defense);
                //提示
                System.out.println("\uD83D\uDCA5" + enemy.name + "对" + player.name + "使用猛击" + "造成了" + damage2 + "点伤害！");
                player.takeDamage(damage2);
                break;
            case "巡风链刃":
                System.out.println("敌人采取了巡风链刃");
                int damage3 = 0;
                for (int i = 0; i < 2; i++) {
                    int temp = calculateDamage(enemy.attack/2, player.defense);
                    damage3 += temp;
                }
                //提示
                System.out.println("\uD83C\uDF00" + enemy.name + "对" + player.name + "使用巡风链刃" + "造成了" + damage3 + "点伤害！");
                //我方扣血
                player.takeDamage(damage3);
                
                break;
            case "铁甲重御":
                System.out.println("敌人采取了铁甲重御");
                //修改变量
                enemy.defending = true;
                System.out.println("\uD83D\uDEE1\uFE0F" + enemy.name + "使用铁甲重御，进入防御状态！");
                break;
            case "火球术":
                System.out.println("敌人采取了火球术");
                int damage4 = calculateDamage((int) (enemy.attack * 1.8), player.defense);
                System.out.println("\uD83D\uDD25" + enemy.name + "对" + player.name + "使用火球术" + "造成了" + damage4 + "点伤害！");
                player.takeDamage(damage4);
                break;
        }
    }

    //状态条工具方法：同时显示血条 + 蓝条
    //HP 用 █，MP 用 ▒，长度各 10 格，总体两行输出
    public String printStatusBar(String name, int HP, int maxHP, int MP, int maxMP) {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append("\n");

        //血条
        int barLen = 15;
        int hpFilled = (int) (HP * 1.0 / maxHP * barLen);
        sb.append("  HP: [");
        for (int i = 0; i < barLen; i++) {
            sb.append(i < hpFilled ? "█" : " ");
        }
        sb.append("] ").append(HP).append("/").append(maxHP).append("\n");

        //蓝条
        int mpFilled = (int) (MP * 1.0 / maxMP * barLen);
        sb.append("  MP: [");
        for (int i = 0; i < barLen; i++) {
            sb.append(i < mpFilled ? "▒" : " ");
        }
        sb.append("] ").append(MP).append("/").append(maxMP);

        return sb.toString();
    }

    //创建玩家英雄
    //交互流程：提示分配 20 点属性点（生命/攻击/防御）→ 构建 Hero 对象 → 添加技能
    //参数 username：角色名称
    //返回：创建好的 Hero 对象
    public Hero createHero(String username) {
        System.out.println("创建您的角色");
        System.out.println("请输入角色名称:" + username);
        //属性分配
        //属性点为20点
        int points = 20;
        //提示：
        System.out.println("请分配属性点（共20点）");
        System.out.println("生命值（每点+10HP）");
        System.out.println("攻击力（每点+2ATK）");
        System.out.println("防御力（每点+1DEF）");
        Scanner scanner = new Scanner(System.in);
        //定义数组把提示的语句存起来
        String[] tips = {"生命值", "攻击力", "防御力"};
        //定义数组记录三个分配的属性点
        int[] pointsArray = new int[3];
        //利用循环分配属性点
        for (int i = 0; i < tips.length; i++) {
            System.out.println("分配点数到：" + tips[i] + "（剩余点数：" + points + "点）");
            //input表示当前用户键盘录入的属性点数
            int input = scanner.nextInt();
            if (input < 0) {
                System.out.println("属性点不能为负数,默认分配0点");
                input = 0;
            }
            if (input > points) {
                System.out.println("属性点不足,剩余属性点全部分配到：" + tips);
                input = points;
            }
            //计算剩余属性点
            points -= input;
            //记录属性点
            pointsArray[i] = input;
        }

        //根据分配的点数构建角色，蓝量固定 100 基础值
        Hero player = new Hero(username,
                100 + pointsArray[0] * 10,   // HP
                100,                          // MP（初始固定 100）
                10 + pointsArray[1] * 2,     // attack
                0 + pointsArray[2] * 1);      // defense

        player.addSkill("普通攻击");
        player.addSkill("强力一击");
        player.addSkill("生命汲取");
        return player;
    }

    //玩家回合：选择行动（1.普通攻击 2.强力一击 3.生命汲取）
    public void playerTurn(Hero player, Enemy enemy) {
        System.out.println("⚔\uFE0F 你的回合 ⚔\uFE0F");
        System.out.println("请选择你的行动：");
        System.out.println("1.普通攻击（不耗蓝）");
        System.out.println("2.强力一击（耗20蓝，180%伤害）");
        System.out.println("3.生命汲取（耗15蓝，恢复0~20HP）");
        System.out.println("4.使用消耗品（回复血量，不耗蓝）");

        Scanner scanner = new Scanner(System.in);
        String chooce = scanner.next();
        switch (chooce) {
            default:
                System.out.println("没有此操作，默认普通攻击");
            case "1":
                //普通攻击：我方的攻击力-敌人的防御力

                int damage1 = calculateDamage(player.attack, enemy.defense);
                System.out.println("\uD83D\uDCA5" + player.name + "对" + enemy.name+"使用普通攻击" + "造成了" + damage1 + "点伤害！");
                //敌人受到伤害，HP减少
                enemy.takeDamage(damage1);
                break;
            case "2":
                //强力一击：消耗 20 蓝量，造成 180% 攻击力的伤害
                if (!player.spendMP(20)) {
                    System.out.println("蓝量不足，无法使用强力一击！");
                    break;
                }
                int damage2 = calculateDamage((int) (player.attack * 1.8), enemy.defense);
                System.out.println("💥消耗20点蓝量，" + player.name + "对" + enemy.name + "使用强力一击造成了" + damage2 + "点伤害！");
                enemy.takeDamage(damage2);
                break;
            case "3":
                //生命汲取：消耗 15 蓝量，随机恢复 0~20 HP
                if (!player.spendMP(15)) {
                    System.out.println("蓝量不足，无法使用生命汲取！");
                    break;
                }
                int healHP = new Random().nextInt(21);
                player.heal(healHP);
                System.out.println("✚ 消耗15点蓝量，恢复了" + healHP + "点HP！");
                break;
            case "4":
                //使用消耗品：从背包中选择一件物品回复血量
                if (Consumable.packageList.isEmpty()) {
                    System.out.println("🎒 背包空空如也，没有可用的消耗品！");
                    break;
                }
                Consumable.showPackage();
                System.out.println("请输入要使用的消耗品编号：");
                String itemChoice = scanner.next();
                try {
                    int heal = Consumable.useItem(Integer.parseInt(itemChoice));
                    if (heal > 0) {
                        player.heal(heal);
                        System.out.println("✚ 使用消耗品成功，恢复了" + heal + "点HP！");
                    } else {
                        System.out.println("没有此编号的消耗品！");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("输入无效，本轮未使用消耗品！");
                }
                break;

        }
    }
    //作用：用来计算双方战斗造成的伤害
    //calculate：计算
    //普通攻击：我方的攻击力-敌人的防御力，最低伤害为1
    //强力一击：我方的攻击力*百分比（1.8）-敌人的防御力，最低伤害为1
    public int calculateDamage(int attack, int defense) {
        int damage = attack - defense;
        if (damage <= 0){
            damage = 1; // 确保伤害最小为1
        }
        return damage;
    }

    //嘲讽话术库：提前定义好数组，存入一大批嘲讽话术，敌人胜利后随机抽取一句
    private static final String[] TAUNTS = {
            "哼！就这点实力也敢来挑战本大爷？",
            "不堪一击，回家再练个十年吧！",
            "啧啧啧，我都还没热身呢，你怎么就躺下了？",
            "弱者，连被我记住名字的资格都没有！",
            "哈哈哈哈！这就是所谓的勇者？简直笑死人了！",
            "你的结局，从踏上战场的那一刻起就已经注定了！",
            "别走啊，再多陪我玩一会儿嘛，我还没打够呢！",
            "就这？我奶奶出手都比你有气势！",
            "给我记住了，打败你的人是我！",
            "勇气倒是可嘉，只可惜实力太弱了！",
            "原来传说中的对手这么不禁打，真是扫兴！",
            "你的攻击就像挠痒痒一样，能不能再用力点？",
            "看见没？这就是实力的差距，乖乖认命吧！",
            "下次投胎，记得选个强力点的职业！",
            "与其出来丢人现眼，不如回去多喝几瓶药水！",
            "跪下求饶的话，我或许还能让你输得体面一点！",
            "战场可不是过家家，小朋友，这里很危险的！",
            "赢你？我甚至都还没用尽全力！",
            "你的墓碑上，我会帮你写上“不自量力”四个大字！",
            "感谢你送来的胜场，欢迎下次再来送死！"
    };

    //从嘲讽话术数组中随机抽取一句返回
    public String randomTaunt() {
        Random r = new Random();
        return TAUNTS[r.nextInt(TAUNTS.length)];
    }
}

