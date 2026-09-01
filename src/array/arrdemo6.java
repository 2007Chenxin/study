package array;

import java.util.Scanner;

public class arrdemo6 {
    public static void main(String[] args) {
        /*
        已知数组元素{33，5，22，44，55，33}
        键盘录入一个数字，判断该数字是否在数组中
        如果查找的数据出现多次，只要显示一次即可
        如果在数组中，则输出该数字在数组中第一次出现的位置
        如果不在数组中，则输出“该数字不在数组中”
        */

        // 定义一个数组
        int[] arr = {33, 5, 22, 44, 55, 33};
        // 键盘录入一个数字
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数字：");
        int num = sc.nextInt();
        // 判断该数字是否在数组中
        // 假设该数字不在数组中 false
        boolean isExist = false;
        // 遍历数组，查找该数字
        for (int i = 0; i < arr.length; i++) {
            // 如果找到了该数字，就输出它的位置并设置isExist为true
            if (arr[i] == num) {
                System.out.println("该数字在数组中第一次出现的位置是：" + i);
                isExist = true;

                break;//如果找到了，就退出循环
            }
        }
        if (!isExist) {
            System.out.println("该数字不在数组中");
        }
        }
    }

