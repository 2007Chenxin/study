public class switchdemo6 {
    /*
    switch新特性：
    1.箭头：->
    2.case后面可以写多个值
    3.switch可以有运行结果
    4.yield关键字 类似于返回值*/
    /*static void main() {
        int number = 1;
       String name= switch (number) {
           case 1, 2, 3 -> {
               yield "一";//如果说这里的语句只有一行，那么大括号和yield可以省略
           }
           case 4, 5, 6 -> {
               yield "二";
           }
           case 7, 8, 9 -> {
               yield "三";
           }
           default -> {
               yield "无";
           }
       };
       System.out.println(name);*/
    }
//利用switch模拟计算器+-*/
static void main() {
    int a = 10;
    int b = 20;
    char operator = '-';
    int result = switch (operator) {
        case '+' -> a + b;
        case '-' -> a - b;
        case '*' -> a * b;
        case '/' -> a / b;
        default -> 0;
    };
    System.out.println(result);
}

