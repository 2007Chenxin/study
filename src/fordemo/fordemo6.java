package fordemo;

public class fordemo6 {
    static void main() {
        //有一组特殊的数字，从第三项开始，每一项都是前两项的数字和，请问第十项数字是多少？
        //0 1 1 2 3 5 8 13 21 34 55 89...


        //定义两个变量，分别表示前两项的数字
        int a = 0;
        int b = 1;
        //定义一个变量，赋值为0，表示a和b后一项的值
        int c = 0;
        //利用循环不断获取这些特殊数字每一项的值

        for(int i = 3; i <= 10; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        System.out.println("第十项数字是：" + c);
    }
}
