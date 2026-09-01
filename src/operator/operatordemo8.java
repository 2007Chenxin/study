package operator;

import java.util.Scanner;

public class operatordemo8 {
    static void main() {
        //1.键盘录入你和你朋友的身高，比一比谁更高
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入你的身高:");
        double myHeight = scanner.nextDouble();
        System.out.println("请输入你朋友的身高:");
        double friendHeight = scanner.nextDouble();
        boolean isTaller = myHeight >= friendHeight;
        System.out.println(isTaller);
    }
}
