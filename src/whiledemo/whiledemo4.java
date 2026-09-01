package whiledemo;

import java.util.Scanner;

public class whiledemo4 {
    static void main() {
        /*
        给一个整数n，请计算其所有位数之和，若n为负数，先求绝对值*/


        //键盘录入一个整数
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int n = scanner.nextInt();
        //求绝对值
        if (n < 0) {
            n = -n;
        }
        //用while循环求位数之和
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        System.out.println("所有位数之和为：" + sum);
    }
}
