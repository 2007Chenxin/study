package controllerloop;

public class Test4 {
    static void main() {
        for (int i=1; i<=3; i++){
            //先打印第一部分
            for (int j=i; j<=2; j++){
                System.out.print(" ");
            }
            //再打印第二部分
            for (int k=1; k<=i; k++){
                System.out.print("*");
            }
            //再打印第三部分
            for (int l=1; l<=3; l++){
                System.out.print("*");
            }
            //再打印第四部分
            for (int m=i; m<=2; m++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
