package ifdemo;

import java.util.Scanner;

public class ifdemo10 {
    static void main() {
        /*
        规则：
        输入变量x,y,判断点所在的区域
        情况1：原点（x=0,y=0）
        情况二：第一象限，第二象限，第三象限，第四象限
        情况三：x轴上（y=0）
        情况四：y轴上（x=0）
         */
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入x的值：");
        int x = scanner.nextInt();
        System.out.println("请输入y的值：");
        int y = scanner.nextInt();
        if (x == 0 && y == 0) {
            System.out.println("点在原点");
        } else if (x > 0 && y > 0) {
            System.out.println("点在第一象限");
        } else if (x < 0 && y > 0) {
            System.out.println("点在第二象限");
        } else if (x < 0 && y < 0) {
            System.out.println("点在第三象限");
        } else if (x > 0 && y < 0) {
            System.out.println("点在第四象限");
        } else if (x == 0) {
            System.out.println("点在y轴上");
        } else {
            System.out.println("点在x轴上");
        }
    }
}
