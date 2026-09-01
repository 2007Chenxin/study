package operator;

public class operatordemo5 {
    static void main() {
        //1
        byte b = 100;
        short s = 200;
        double d = 20.3;


        //请输出下面代码在计算时，类型转换的情况
        //1.b+s
        //先把byte类型的100和short类型的200提升为int类型
        //结果：300（int）


        //2. 300(int) +d
        //先把int类型的300和double类型的20.3提升为double类型
        //结果：320.3（double）
        double result1 = b + s + d;
        System.out.println(result1);
    }
}
