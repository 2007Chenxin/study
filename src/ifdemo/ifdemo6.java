package ifdemo;

import java.util.Scanner;

public class ifdemo6 {
    static void main() {
        /*
        卡拉兹函数：
        若 n 为偶数，则计算 n = n / 2
        若 n 为奇数，则计算 n = 3 * n + 1
        输入一个正整数 n，输出卡拉兹函数的计算结果
        */
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个正整数：");

        int n = scanner.nextInt();
        if (n != 1) {

            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
            System.out.println(n);
        }else {
            System.out.println("输入的数已经是最小正整数1");
        }

        }
    }

