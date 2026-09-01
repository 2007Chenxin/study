package controllerloop;

public class Test1 {
    static void main() {
        /*
        打印四行五列的
        *****
        *****
        *****
        *****
        限定每行只能输出一个
        */
        //*****
        //System.out.println("*****");先打印，后换行
        //System.out.print("*****");只打印，不换行


        for (int j = 1; j <= 4; j++) {
            for (int i = 1; i <= 5; i++) {
                System.out.print("*");
            }
            System.out.println(); // 换行
        }
    }
}


