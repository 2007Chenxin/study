package controllerloop;

public class contiuedemo2 {
    static void main() {
        //循环打印1到100之间的数字，如果这些数字包含7或者7的倍数，则输出"过"
        //包含7或者7的倍数
        for (int i = 1; i <= 100; i++) {
            if (i % 7 == 0 || i % 10 == 7 || i / 7 == 0) {
                System.out.println("过");
                continue;
            }
            System.out.println(i);
        }
    }
}
