package bianliang.bianliang;

import java.util.Scanner;

public class demo7 {
    static void main() {
        /*定义两个整数变量，键盘录入，分别为两个变量赋值。
        求两个数的和并进行打印*/
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入第一个整数：");
        int num1 = scanner.nextInt();
        System.out.println(num1);

        //让scanner再次接收第二个整数
        System.out.println("请输入第二个整数：");
        int num2 = scanner.nextInt();
        System.out.println(num2);

        //求两个数的和并进行打印
        int sum = num1 + num2;
        System.out.println("两个数的和为：" + sum);
    }
}
