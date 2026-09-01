package MethodDemo;

public class methodDemo4 {
    static void main() {
        //定义一个方法打印九九乘法表
        printMultiplicationTable();
    }
    //定义一个方法打印九九乘法表
    //没有参数，调用的时候，实参也是空着的
   public static void printMultiplicationTable() {//multiplication table  乘法表
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + "*" + i + "=" + (i * j) + "\t");
            }
            System.out.println();
        }
    }
}
