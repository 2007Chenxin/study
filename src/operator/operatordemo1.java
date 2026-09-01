package operator;

public class operatordemo1 {
    static void main() {
        /*算数运算符：+ - * / %
        整数计算，小数计算
        */
        //整数计算
        int a = 10;
        int b = 3;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);
        System.out.println("-------------------------------------------");
        //小数计算
        //细节：
        //小数直接计算时，结果可能不精确

        double c = 10.0;
        double d = 3.0;
        System.out.println(c + d);
        System.out.println(c - d);
        System.out.println(c * d);
        System.out.println(c / d);
        System.out.println(c % d);
    }
}
