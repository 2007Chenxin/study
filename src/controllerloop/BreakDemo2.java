package controllerloop;

import java.util.Scanner;

public class BreakDemo2 {
    static void main() {
        /*
        需求：初始最大生命值200，受到X点伤害，技能恢复Y点血，X和Y由键盘录入
        假设游戏人物不会死亡，最少1点血
        问：最终游戏人物血量是多少？
        */
        //1.定义变量记录人物生命值
        int HP = 200;
        //键盘录入一个值，表示当前人物受到的伤害

        Scanner scanner = new Scanner(System.in);
        int damage=0;
        while (true) {
            System.out.println("请输入当前人物受到的伤害：");
            damage = scanner.nextInt();
            if (damage > 0) {
                break;
            }else {
                System.out.println("输入的伤害值无效，请重新输入！");
            }
        }

        //计算当前人物血量
        HP = HP - damage;
        if (HP<=0){
            HP = 1;
        }
        System.out.println("当前人物血量为：" + HP);
        //键盘录入一个值，表示技能恢复的血量
        int recovery=0;
        while (true){
            System.out.println("请输入技能恢复的血量：");
             recovery = scanner.nextInt();
            if (recovery > 0){
                break;
            }else {
                System.out.println("输入的恢复值无效，请重新输入！");
            }
        }

        //计算当前人物血量
        HP = HP + recovery;
        if (HP>200){
            HP = 200;
        }
        System.out.println("当前人物血量为：" + HP);
    }
}
