package MethodDemo;

public class MethodDemo1 {
    static void main() {
          /*
        定义一个方法，求两个数的和
        定义格式：public static(访问修饰符) 返回值类型 方法名(参数1，参数2，...) {
            方法体；
            return; //返回值
        }
        调用格式：
        方法名（参数1,参数2，...）
        */

        //方法跟方法之间是平级的，不能嵌套定义
        //方法不会主动运行，需要调用
        //小括号中的参数要一一对应（个数，类型）
        int a = 10;
        int b = 20;
        int sum = getSum(a, b);
        System.out.println("The sum is: " + sum);

        int add = getSum(10, 20);
        System.out.println("The add is: " + add);


        int jia = getSum(100, 200);
        System.out.println("The jia is: " + jia);
    }

    public static int getSum(int a, int b) {//public 访问修饰符，表示该方法可以被所有类访问
        return a + b;

    }
}