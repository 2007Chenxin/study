package ifdemo;

public class ifdemo4 {
    static void main() {
        /*
        需求：定义一个小数表示成绩
        判断学生的考试成绩，如果大于等于60分，输出“及格”，否则输出“不及格”
        */
        //定义一个变量表示成绩
        double score = 69.5;
        //先判断成绩是否合理
        if (score >= 0 && score <= 100) {
          System.out.println("合理");
            //判断成绩是否及格
            if (score >= 60) {
                System.out.println("及格");
            } else {
                System.out.println("不及格");

            }
        }else {
            System.out.println("不合理");
        }

    }
}