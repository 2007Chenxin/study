package operator;

public class operator13 {
    static void main() {
        //寻找7的有缘数，定义一个两位整数，只要该数字包含7或7的倍数，即为7的有缘数
        int number = 21;

        //包含7：个位或者十位是7
        //倍数：7的倍数：number%7==0
        int ge = number % 10;
        int shi = number / 10;

        boolean isFriendOf7 = ge == 7 || shi == 7 || number % 7 == 0;
        System.out.println(isFriendOf7);
    }
}
