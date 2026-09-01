package whiledemo;

public class whiledemo2 {
    static void main() {
        /*
        假设你在银行存了100000元，银行给出的复利是1.7%，问：几年后你的存款会翻倍？
        for：范围和次数      while：只有结束条件
        */
        //定义变量记录本金
        double money = 100000;
        //定义变量记录期望金额
        double targetMoney = 200000;
        //定义变量记录年数
        int year = 0;
        while (money < targetMoney) {
            money += money * 0.017;
            year++;
        }
        System.out.println(year);

        //单利
        //计算一年的利息
        double interest = money * 0.017;
        System.out.println(100000/interest);
    }
}
