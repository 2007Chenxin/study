package ifdemo;

import java.util.Scanner;

public class ifdemo5 {
    static void main() {
        /*
        需求：小明每次订外卖都会在多家平台对比，看谁的优惠力度大
        已知：饱了么App全场9折优惠
        美单App满30减10
        请问：
        小明买了一顿饭，价格为50元，请问在饱了么App和美单App哪个平台更优惠？
        如果价格不确定，由键盘录入呢？
        */
        //定义一个变量表示价格
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入价格：");
        double price = scanner.nextDouble();
        double price1 = price * 0.9;
        double price2 = price;
        if (price >= 30) {
            price2 = price - 10;
        } else {
            price2 = price;
        }
        if (price1 < price2) {
            System.out.println("饱了么App更优惠");
        } else {
            System.out.println("美单App更优惠");
        }
    }
}

