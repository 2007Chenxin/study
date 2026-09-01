package fordemo;

public class fordemo4 {
    static void main() {
        //求1-100之间的偶数和
        int sum = 0;
        for(int i = 1; i <= 100; i++) {
            if(i % 2 == 0) {
                sum += i;
            }
        }
        System.out.println("1-100之间的偶数和是：" + sum);
    }
}
