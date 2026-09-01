package array;

import java.util.Scanner;

public class arrdemo4 {
    static void main() {
        //需求：键盘录入5个整数，存入数组当中，并进行遍历
        //动态初始化：
        //数据类型 数组名 [] = new 数据类型[数组长度];
//一个循环，一个判断，只做一件事
        //创建数组
        int[] arr = new int[5];
        //键盘录入数据
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            System.out.println("请输入一个整数：");
            //直接将录入的数据存入数组
            arr[i] = sc.nextInt();
        }
        //遍历数组
        for (int i = 0; i < arr.length; i++)
            System.out.println(arr[i]);
    }
}
