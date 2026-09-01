package ifdemo;

import java.util.Scanner;

public class ifdemo7 {
    static void main() {
        /*
        需求：很多App都有不同的优惠券
        全场商品满10减8
        全场商品满50减30
        全场商品满100减50
        全场商品满200减90

        会员卡，全场8折
        请问：会员卡和优惠券不能同时使用，最优惠的价格是多少？
        */
        //定义一个变量表示价格
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入价格：");
        double price = scanner.nextDouble();
        //定义一个变量表示使用优惠券之后，可以少付的钱
        double discountPrice = 0;
        if (price>0){
            if (price>=0&&price<10){
                discountPrice = 0;
            }else if (price>=10&&price<50){
                discountPrice = 8;
            }else if (price>=50&&price<100){
                discountPrice = 30;
            }else if (price>=100&&price<200){
                discountPrice = 50;
            }else {
                discountPrice = 90;
            }
        }else {
            System.out.println("价格不能为负数");
        }
        System.out.println("使用优惠券之后，可以少付的钱为："+discountPrice);
        //定义一个变量表示使用会员卡之后少付的钱
        double memberDiscount = price * 0.2;
        //判断
        if (memberDiscount>discountPrice){
            System.out.println("使用会员卡更优惠："+(price-memberDiscount));
        }else {
            System.out.println("使用优惠券更优惠："+(price-discountPrice));
        }
    }
}
