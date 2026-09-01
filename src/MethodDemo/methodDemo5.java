package MethodDemo;

public class methodDemo5 {
    static void main() {
        //定义两个长方形，判断哪个长方形的面积更大
        //如何定义方法
        /*
        小窍门：1.观察大段代码中，反复使用的独立功能是什么？   反复使用+独立功能
        2.这个功能需要什么才能完成？---形参
        方法的调用处，是否需要这个独立功能的结果继续做其他事情
        */

        double rect1Area = getArea(5.5, 4.5);
        double rect2Area = getArea(6.5, 4.5);
        if (rect1Area > rect2Area) {
            System.out.println("长方形1的面积更大");
        } else if (rect1Area < rect2Area){
            System.out.println("长方形2的面积更大");
        } else {
            System.out.println("两个长方形的面积相等");
        }
    }
    public static double getArea(double length, double width) {
        return length * width;
    }
}
