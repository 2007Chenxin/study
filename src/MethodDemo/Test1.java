package MethodDemo;

import java.util.Scanner;

public class Test1 {
    static void main() {
        /*
        跳水比赛有五个评委打分，分数在0~100之间。去掉一个最高分，一个最低分，求平均分。
        改平均分为选手的最终得分
        要求1：键盘录入五个整数存入数组当中，如果分数超出范围需要重新录入
        要求2：定义方法完成求数组中的最大值和最小值
        要求3：计算五名评委的总分
        要求4：总分-最大值-最小值，求选手最终得分
        */
        Scanner scanner = new Scanner(System.in);
        int[] scores = new int[5];
        for (int i = 0; i < scores.length; i++) {
            System.out.println("请输入第" + (i + 1) + "个评委的分数：");
            int score = scanner.nextInt();
            if (score < 0 || score > 100) {
                System.out.println("输入的分数超出范围，请重新输入！");
                i--;
            } else {
                scores[i] = score;
            }
        }
        int max = getMax(scores);
        int min = getMin(scores);
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        int finalScore = sum - max - min;
        System.out.println("选手的最终得分是：" + finalScore);
    }
    //方法
    public static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    public static int getMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }
}
