package array;

public class arrDemo2 {
    public static void main(String[] args) {
       /*
       数组中的元素访问：
       1.获取
       2.修改*/
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println(arr[4]);

        //修改
        //arr[索引]=新数据
        //注：一旦修改完成，原来的数据会被覆盖
        arr[0] = 100;
        System.out.println(arr[0]);
        System.out.println(arr[1]);
    }
}
