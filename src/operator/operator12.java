package operator;

import java.util.Scanner;

public class operator12 {
    static void main() {
        //键盘录入一个四位整数，判断是否为回文数
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个四位整数：");
        int number = scanner.nextInt();
        //判断是否为回文数
        int ge = number % 10;
        int shi = number / 10 % 10;
        int bai = number / 100 % 10;
        int thousand = number / 1000;
        System.out.println(ge);
        System.out.println(shi);
        System.out.println(bai);
        System.out.println(thousand);
        boolean isPalindrome = ge == thousand && shi == bai;
        System.out.println(isPalindrome);

    }
}
