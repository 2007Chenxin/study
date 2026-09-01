package array;

import java.util.Random;

public class Test1 {
    static void main() {
        /*
        已知数组元素为{1，2，3，4，5，6，7，8，9，10}
        要求：将数组中的元素打乱
        细节1：如何交换两个变量中的数据
        细节2：如何生成一个随机数？Random类
        */
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        //遍历数组
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
           // System.out.print(arr[i] + " ");i是索引，arr[i]是元素
            int randomIndex = r.nextInt(arr.length);//random(n)生成0到n-1之间的随机数
            int temp = arr[i];
            arr[i] = arr[randomIndex];
            arr[randomIndex] = temp;
        }
        //遍历数组,打印打乱后的数组
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");//i是索引，arr[i]是元素
        }
    }
}
