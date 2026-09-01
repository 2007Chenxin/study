package bianliang.bianliang;

public class demo {
    static void main() {
        /*微信余额：0元
        支付宝余额：10元
        银行卡余额：20元
        问题一：请问总共有多少钱？
        问题二：微信收了10元的红包，又发了2元红包，余额是多少？*/


        //1.定义一个变量记录微信余额
        double a = 0;
        //定义一个变量记录支付宝的余额
        double b = 10;
        //定义一个变量记录银行卡的余额
        double c = 20;
        //输出现在总共有多少钱
        System.out.println(a+b+c);
        //微信收了10元的红包，又发了2元红包，微信余额是多少
        System.out.println(a+10-2);
    }
}
