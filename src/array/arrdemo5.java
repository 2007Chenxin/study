package array;

public class arrdemo5 {
    static void main() {
        /*
        数组常见问题：
        索引越界*/

        //定义一个数组
        int[] arr = {10, 20, 30, 40, 50};
        int index = 10; // 索引
        if (index >= 0 && index < arr.length)
            System.out.println(arr[index]);
        else
            System.out.println("索引越界");
       /* for (int i = 0; i < arr.length; i++)
            System.out.println(arr[i]);*/
    }
}
