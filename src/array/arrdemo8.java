package array;

public class arrdemo8 {
    public static void main(String[] args) {
        //交换两个变量中的数据
        int a = 10;
        int b = 20;
        System.out.println("交换前：a = " + a + ", b = " + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println("交换后：a = " + a + ", b = " + b);
    }
}
