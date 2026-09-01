package fordemo;

import java.util.Scanner;

public class fordemo7 {
    static void main() {
        //S(n)=1-2+3-4+...+n
        //键盘录入一个数据，表示循环范围
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个正整数：");
        int n = scanner.nextInt();
        //定义求和变量
        int S = 0;
        //循环变量i从1到n，判断i的奇偶性，如果i是偶数，则从S中减去i，如果i是奇数，则从S中加上i
        for(int i = 1; i <= n; i++) {
            if(i % 2 == 0) {
                S -= i;
            } else {
                S += i;
            }
        }
        System.out.println( S);
    }
}
