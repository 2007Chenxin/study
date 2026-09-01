package operator;

public class operatordemo6 {
    static void main() {
        //实现字母大小写转换，将大写转换为小写
        //A->a

        //定义变量记录A
        char ch = 'A';
        //将A转换为a
        char c2 = (char) (ch + 32);
        System.out.println(c2);
    }
}
