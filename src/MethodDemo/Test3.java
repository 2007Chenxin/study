package MethodDemo;

import java.util.Scanner;

public class Test3 {
    static void main() {
        /*
        某快递公司运费规则如下（首重1kg,超出部分按kg计算，不是1kg按1kg计算）
        首重1kg，10元
        超出1~5kg，每kg加收2元
        超出5kg以上，每kg加收1.5元
        键盘录入小数，用户快递的重量，计算最终结果
        要求1：快递重量必须大于0，否则提示"输入的重量无效，请重新输入"
        要求2：不同价位的计算单独定义方法
        */
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入快递重量：");
        double weight = scanner.nextDouble();
        if (weight <= 0) {
            System.out.println("输入的重量无效，请重新输入");
        } else {
            double freight = calculateFreight(weight);
            System.out.println("快递重量为：" + weight + "kg，运费为：" + freight + "元");
        }
    }
    static double calculateFreight(double weight) {
        if (weight <= 1) {
            return 10;
        } else if (weight <= 5) {
            return 10 + (weight - 1) * 2;
        } else {
            return 10 + 4 * 2 + (weight - 5) * 1.5;
        }
    }
}




