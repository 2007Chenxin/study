package controllerloop;

public class breakdemo1 {
    static void main() {
        //break:不能单独出现，只能写在switch或循环中，表示结束、跳出
        for (int i=1;i<=10;i++) {
            if (i==5) {
                break;
            }
            System.out.println(i);
        }
    }
}
