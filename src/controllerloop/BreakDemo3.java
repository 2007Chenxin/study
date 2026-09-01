package controllerloop;

import java.util.Scanner;

public class BreakDemo3 {
    static void main() {
        /*
        键盘录入一个大于2的整数，判断是否为质数
        质数：大于1的自然数，除了1和它本身外，不能被其他自然数整除。
        */
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        while (true) {
            System.out.println("请输入一个大于等于2的整数：");
             num = scanner.nextInt();
            if (num >= 2) {
                break;
            } else {
                System.out.println("输入的数字无效，请重新输入！");
            }
        }
       // 判断是否为质数
        int count=0;
        for (int i = 2; i <= num-1; i++) {
            if (num % i == 0) {
                count++;
                //只要找到了一个数字能被num整除，那么num就不是质数，后面的数据就没必要进行判断
                break;
            }
        }

        if (count == 0) {
            System.out.println(num + "是质数");
        } else {
            System.out.println(num + "不是质数");
        }

    }
}
