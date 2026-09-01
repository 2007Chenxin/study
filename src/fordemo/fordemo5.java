package fordemo;

import java.util.Scanner;

public class fordemo5 {
    static void main() {
        //键盘录入两个数字，表示一个范围

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字：");
        int a = sc.nextInt();
        System.out.println("请输入第二个数字：");
        int b = sc.nextInt();

        //求两个数字的max和min
        int max = a > b ? a : b;
        int min = a < b ? a : b;
        /*System.out.println("max = " + max + ", min = " + min);*/

        //统计在这个范围中既能被3整除，又能被5整除的数字有多少？
        //累加思想：数字-->sum
        //统计思想：count-->满足条件++
        int count = 0;
        for (int i = min; i <= max; i++)
            if (i % 3 == 0 && i % 5 == 0) {
                count++;
            }
        System.out.println("在" + min + "到" + max + "之间，既能被3整除，又能被5整除的数字有：" + count + "个");
    }
}
