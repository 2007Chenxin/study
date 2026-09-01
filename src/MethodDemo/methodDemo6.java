package MethodDemo;

public class methodDemo6 {
    static void main() {
        /*
        定义方法完成以下需求
        1.求两个整数的和
        2.求三个整数的和
        3.求四个整数的和
        */
        int result1 = sum(10, 20);
        int result2 = sum(10, 20, 30);
        int result3 = sum(10, 20, 30, 40);
        System.out.println("result1 = " + result1);
        System.out.println("result2 = " + result2);
        System.out.println("result3 = " + result3);
    }
    //方法
    public static int sum(int a, int b) {
        return a + b;
    }
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }
    public static int sum(int a, int b, int c, int d) {
        return a + b + c + d;
    }
}
