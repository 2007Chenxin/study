package array;

import java.util.Random;

public class Test3 {
    static void main() {
        //获取10个0~100的随机数，并存储到数组中，要保证数据不重复
        int[] arr = new int[10];
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
            int num = r.nextInt(101);
            arr[i] = num;
            for (int j = 0; j < i; j++)
                if (arr[i] == arr[j]) {
                    i--;
                    break;
                }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
