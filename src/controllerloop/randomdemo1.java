package controllerloop;

import java.util.Random;
import java.util.Scanner;

public class randomdemo1 {
    public static void main(String[] args) {
        /*
        生成一个1~100之间的随机数，利用键盘录入模拟猜的动作，一直猜，直到猜中为止*/

        //找到random
        Random random = new Random();
        int num = random.nextInt(1, 101);
        Scanner scanner = new Scanner(System.in);
        int guess;
        do {
            System.out.print("请输入你的猜测：");
            guess = scanner.nextInt();
            if (guess > num) {
                System.out.println("太大了");
            } else if (guess < num) {
                System.out.println("太小了");
            } else {
                System.out.println("恭喜你，猜对了！");
            }
        } while (guess != num);
    }
}
