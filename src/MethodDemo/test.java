package MethodDemo;

public class test {
    public static void main(String[] args) {
        int[] arr = {10, 20};
        System.out.println("交换前：a = " + arr[0] + ", b = " + arr[1]);
        change(arr);
        System.out.println("交换后：a = " + arr[0] + ", b = " + arr[1]);
    }

    public static void change(int[] arr) {
        int temp = arr[0];
        arr[0] = arr[1];
        arr[1] = temp;
    }
}
