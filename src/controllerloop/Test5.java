package controllerloop;

public class Test5 {
    static void main() {
        //打印九九乘法表

        //外循环：控制行数
        for (int i = 1; i <= 9; i++) {
            //内循环：控制每行的列数
            for (int j = 1; j <= i; j++) {
                System.out.print(j + "*" + i + "=" + i * j + "\t");
            }
            System.out.println();
        }
    }
}
