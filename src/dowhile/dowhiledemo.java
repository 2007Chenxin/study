package dowhile;

import java.util.FormatFlagsConversionMismatchException;

public class dowhiledemo {
    static void main() {
        //利用do-while循环输出5行“Hello world”
       /* int i=1;
        do {
            System.out.println("Hello world");
            i++;
        } while (i<=5);*/
        for (int i=10;i<=5;i++)
            System.out.println("Hello world");
        }
    }
//特点：先执行，后判断，循环至少执行一次
//for while :先判断，后执行，循环次数固定
