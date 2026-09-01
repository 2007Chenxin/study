package operator;

import java.util.Scanner;

public class operator11 {
    static void main() {
        //键盘录入一个整数，判断是否不在1~10之间
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int number = scanner.nextInt();
        //判断是否不在1~10之间
        boolean isNotBetween1And10 = number <= 1 | number >= 10;
        System.out.println(isNotBetween1And10);
    }
}
