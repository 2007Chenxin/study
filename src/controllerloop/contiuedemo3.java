package controllerloop;

import java.util.Scanner;

public class contiuedemo3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入一个正整数n：");
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            if (i % 4 == 0 || containsFour(i)) {
                continue;
            }
            System.out.print(i + " ");
        }
    }

    static boolean containsFour(int num) {
        while (num > 0) {
            if (num % 10 == 4) return true;
            num /= 10;
        }
        return false;
    }
}
