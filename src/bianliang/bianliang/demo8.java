package bianliang.bianliang;

import java.util.Scanner;

public class demo8 {
    static void main() {
        //BMI = weight / (height * height)

        //1.键盘录入体重  KG
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入体重:");
        double weight = scanner.nextDouble();
        //2.键盘录入身高  M
        System.out.println("请输入身高:");
        double height = scanner.nextDouble();
        //3.计算BMI
        double bmi = weight / (height * height);
        System.out.println(bmi);
    }
}
