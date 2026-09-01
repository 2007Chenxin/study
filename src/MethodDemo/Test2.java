package MethodDemo;

import java.util.Scanner;

public class Test2 {
    static void main() {
        /*
        班主任需要统计10名学生的数学成绩（0~100分）
        计算及格率，平均分，并找出最高分
        要求1：键盘录入10名学生的数学成绩，存储到数组中，超出范围，提示"成绩无效，请重新录入"
        要求2：定义方法，求及格人数，根据及格人数求及格率
        要求3：定义方法，求总分，根据总分求平均分
        要求4：定义方法，求最高分
        */
        Scanner scanner = new Scanner(System.in);
        int[] scores = new int[10];
        for (int i = 0; i < scores.length; i++) {
            System.out.println("请输入第" + (i + 1) + "个学生的数学成绩：");
            int score = scanner.nextInt();
            if (score < 0 || score > 100) {
                System.out.println("成绩无效，请重新录入");
                i--;
            } else {
                scores[i] = score;
            }
        }
        //求及格率
        int passCount = getPassRate(scores);
        System.out.println("及格人数为：" + passCount);
        //求及格率，及格率为百分数形式，例如：50%
        System.out.println("及格率为：" + ((double) passCount / scores.length)*100 + "%");
        //求平均分
        int totalScore = getTotalScore(scores);
        System.out.println("平均分为：" + (double) totalScore / scores.length);
        //求最高分
        int highestScore = getHighestScore(scores);
        System.out.println("最高分为：" + highestScore);
    }
    //求及格人数
    public static int getPassRate(int[] scores) {
        int passCount = 0;
        for (int score : scores) {
            if (score >= 60) {
                passCount++;
            }
        }
        return passCount;
    }
    //求总分
    public static int getTotalScore(int[] scores) {
        int totalScore = 0;
        for (int score : scores) {
            totalScore += score;
        }
        return totalScore;
    }

    //求最高分
    public static int getHighestScore(int[] scores) {
        int highestScore = scores[0];
        for (int score : scores) {
            if (score > highestScore) {
                highestScore = score;
            }
        }
        return highestScore;
    }
}
