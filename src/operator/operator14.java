package operator;

public class operator14 {
    static void main() {
        //利用三元运算符，求两个数的最大值
        //定义两个变量，分别赋值
        int a = 10;
        int b = 20;
        //格式：关系表达式 ? 表达式1 : 表达式2
        int max = a > b ? a : b;
        System.out.println(max);
    }
}
