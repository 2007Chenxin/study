package controllerloop;

import java.util.Random;
import java.util.Scanner;

public class randomdemo2 {
    public static void main(String[] args) {
        /*
        生成一个1~100之间的随机数，利用键盘录入模拟猜的动作，一直猜，直到猜中为止
        小保底：只要三次没有猜中，提示用户范围+-5
        大保底：只要10次没有猜中，猜中了

        */


        //找到random
        Random random = new Random();
        int num = random.nextInt(1, 101);
        Scanner scanner = new Scanner(System.in);
        System.out.println(num);
        //定义两个计数器
        int count = 0;
        int guess;
        do {
            System.out.print("请输入你的猜测：");
            guess = scanner.nextInt();
            count++;
            //孩子们，超级大保底来了！
            if (guess != num && count % 10 == 0) {
                num = guess;
            }
                if (guess > num) {
                    System.out.println("太大了");
                } else if (guess < num) {
                    System.out.println("太小了");
                } else {
                    System.out.println("恭喜你，猜对了！");
                }


                //只要用户猜错一次，就进行计数

                if (guess != num && count % 3 == 0) {
                    System.out.println("触发小保底，随机数字的范围：" + (num - 5) + "~" + (num + 5));
                }

        } while (guess != num);

    }
}