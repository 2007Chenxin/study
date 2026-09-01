package controllerloop;

public class Test2 {
    static void main() {
        /*
        打印正三角形
        *
        **
        ***
        ****
        *****
        打印倒三角形
        *****
        ****
        ***
        **
        *
        */
        //打印正三角形
        //外循环：把一行打印N个星的事情，重复五次
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //打印倒三角形
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
