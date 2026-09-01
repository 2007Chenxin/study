package bianliang.bianliang;

//导入Scanner类
import java.util.Scanner;

public class demo6 {
    static void main() {
        /*键盘录入
        1.找到Scanner
        2.干活*/

        //1.找到Scanner
        Scanner scanner = new Scanner(System.in);
        //2.干活
        //接受键盘录入的整数
        /*int num1 = scanner.nextInt();
        System.out.println( num1);*/
        //接受键盘录入的小数
        /*double num2 = scanner.nextDouble();
        System.out.println( num2);*/
        //接受键盘录入的字符串
        String str=scanner.next();
        System.out.println(str);
    }
}
