package bianliang.bianliang;

public class Demo2 {
    static void main() {
        /*我方：叉子                             对方：长手
          攻击：220                             攻击：210
          防御：85                              防御：80
          血量：1012.5                          血量：1223.3
          技能加成：1.2                           技能加成：1.3


          技能造成伤害的公式：攻击力*技能加成-防御力
          普攻造成伤害的公式：攻击力-防御力

          计算：
          我方第一次进行普通攻击，造成多少伤害，对方还剩多少血量
          我方第二次进行技能攻击，造成多少伤害，对方还剩多少血量*/


        //1.定义变量记录我方的攻击力
        int myAttack = 220;
        //2.定义变量记录我方的防御力
        int myDefense = 85;
        //3.定义变量记录我方的血量
        double myBlood = 1012.5;
        //4.定义变量记录我方的技能加成
        double mySkill = 1.2;
        //5.定义变量记录对方的攻击力
        int enemyAttack = 210;
        //6.定义变量记录对方的防御力
        int enemyDefense = 80;
        //7.定义变量记录对方的血量
        double enemyBlood = 1223.3;
        //8.定义变量记录对方的技能加成
        double enemySkill = 1.3;
        //9.我方第一次进行普通攻击，造成多少伤害，对方还剩多少血量
        double myAttackDamage = myAttack - enemyDefense;//普通攻击造成伤害的公式：攻击力-防御力
        double enemyBloodAfterMyAttack = enemyBlood - myAttackDamage;
        System.out.println("我方第一次进行普通攻击，造成多少伤害，对方还剩多少血量");
        System.out.println(myAttackDamage);
        System.out.println(enemyBloodAfterMyAttack);//1083.3
        //10.我方第二次进行技能攻击，造成多少伤害，对方还剩多少血量
        double mySkillDamage = myAttack * mySkill - enemyDefense;//技能造成伤害的公式：攻击力*技能加成-防御力
        double enemyBloodAfterMySkill = enemyBloodAfterMyAttack - mySkillDamage;
        System.out.println("我方第二次进行技能攻击，造成多少伤害，对方还剩多少血量");
        System.out.println(mySkillDamage);
        System.out.println(enemyBloodAfterMySkill);
    }
}
