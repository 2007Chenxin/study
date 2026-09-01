package operator;

import java.util.Scanner;

public class operator9 {
    static void main() {
        //键盘录入一个三位数，判断能否被3整除

        //键盘录入一个三位数
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个三位数：");
        int number = scanner.nextInt();
        //判断能否被3整除
        boolean isDivisibleBy3 = number % 3 == 0;
        System.out.println(isDivisibleBy3);
    }
    }
