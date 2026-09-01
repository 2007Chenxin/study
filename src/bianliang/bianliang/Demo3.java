package bianliang.bianliang;

public class Demo3 {
    static void main() {
        /*变量的注意事项：
        1.只能存在一个值
        2.变量名不能重复
        3.变量在使用之前必须先赋值
        4.一条语句可以定义多个变量，也可以连续赋值
        */

        //变量在使用之前必须先赋值
        int a = 10;
        System.out.println(a);

        //一条语句可以定义多个变量，也可以连续赋值
        /*int b = 20, c = 30, d = 40;
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);*/
        int b,c,d;
        a=b=c=d=10;
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}
