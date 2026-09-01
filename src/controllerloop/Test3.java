package controllerloop;

public class Test3 {
    /*
    以"*"打印平行四边形
      ******
     ******
    ******
    */
    static void main() {
        //外循环：控制图形行数
        for (int i = 1; i <= 3; i++) {
            //内循环：控制每行的空格数和星号数
            for (int j = i; j <= 2; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <=6; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("-------------------------------------------------------");
        //打印梯形
        int n = 3;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i + 1; k++) {
                System.out.print("*");
            }
            System.out.println();
    }
        System.out.println("-------------------------------------------------------");
        //打印菱形
        int c = 5;
        for (int i = 1; i <= c; i++) {
            for (int j = 1; j <= c - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = c - 1; i >= 1; i--) {
            for (int j = 1; j <= c - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("-------------------------------------------------------");
        //打印空心棱形
        int d = 5;
        for (int i = 1; i <= d; i++) {
            for (int j = 1; j <= d-i; j++) {
                System.out.print("#");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                if (k == 1 || k == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for (int i = d - 1; i >= 1; i--) {
            for (int j = 1; j <= d - i; j++) {
                System.out.print("#");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                if (k == 1 || k == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
}
    }
