package operator;

import java.util.Scanner;

public class operatordemo2 {
    static void main() {
        /*
        需求：键盘录入一个三位数，求百位数、十位数、个位数。
        */
        //1.键盘录入一个三位数
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个三位数：");
        int number = scanner.nextInt();
        System.out.println(number);

        //拆分
        //个位
        int ge = number % 10;
        System.out.println("个位数是：" + ge);
        //十位
        int shi = number / 10 % 10;
        System.out.println("十位数是：" + shi);
        //百位
        int bai = number / 100%10;
        System.out.println("百位数是：" + bai);
    }
}
