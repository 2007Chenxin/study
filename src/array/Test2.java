package array;

import java.util.Random;

public class Test2 {
    public static void main(String[] args) {
        //获取10个1~100的随机数，并存储到数组中，要保证数据不重复
        //如果存在重复的随机数，则重新获取，直到数组中没有重复的随机数为止
        //创建一个10个元素的数组
        int[] arr = new int[10];
        Random r = new Random();

        //循环10次，获取随机数，存储到数组中
        for (int i = 0; i < arr.length; ) {//i表示数组的索引,随机数应该存入的位置
            int num = r.nextInt(100) + 1;//r.nextInt(100)获取0~99的随机数，+1获取1~100的随机数
            arr[i] = num;
            int count = 0;
            //判断数组中是否存在重复的随机数
            for (int j = 0; j < i; j++)//遍历数组的索引

                if (arr[i] == arr[j]) {
                    count++;
                    break;
                }
            if (count == 0) {
                arr[i] = num;
                //只有生成满足要求的随机数，i++，否则i不变，继续循环
                i++;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}


