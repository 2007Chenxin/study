package ifdemo;

import java.util.Scanner;

public class ifdemo8 {
    static void main() {
        /*
        用电量计算采取阶梯计费：
        （0~100】度，按0.5元/度计费
        （100~200】度，按0.8元/度计费
        超过200度，按1.2元/度计费
       输入变量usage，表示实际用电量，
       输出总电费cost
        */
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入用电量：");
        int usage = scanner.nextInt();
        double cost = 0;
        if (usage<=100){
            cost = usage * 0.5;
        }else if (usage<=200){
            cost = 100 * 0.5 + (usage-100) * 0.8;
        }else {
            cost = 100 * 0.5 + 100 * 0.8 + (usage-200) * 1.2;
        }
        System.out.println("总电费为："+cost);
    }
}
