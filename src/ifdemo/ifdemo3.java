package ifdemo;

public class ifdemo3 {
    static void main() {
        /*
        if语句的细节
        1.大括号的位置：左括号位于上一行的结尾，不要单独写一行
        2.如果if语句只有一条语句，可以省略大括号，但不推荐
        3.小括号后面不能有分号这样会拆分语句
        4.判断布尔类型的变量，直接把变量名写在小括号里面
        */

        //判断布尔类型的变量，直接把变量名写在小括号里面
        boolean b = true;
        if (b==true){
            System.out.println("b是true");
        }
    }
}
