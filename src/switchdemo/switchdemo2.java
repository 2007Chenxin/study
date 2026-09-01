package switchdemo;

public class switchdemo2 {
    static void main() {
        /*
        switch注意点：
        1.表达式：结果（字符/整数byte/short/int/char/枚举/字符串）------跳转表，索引不支持小数，也不支持大的整数
        2.case:被匹配的值，只能是真实数据
        3.case:值不能重复
        4.break：表示中断，结束的意思，结束switch语句---Java关键字
        5.default:所有情况下都不匹配，执行该处内容
        */
        int number = 10;
        switch (number) {
            case 1:
                System.out.println("一");
                break;
            case 2:
                System.out.println("二");
                break;
            case 3:
                System.out.println("三");
                break;
            default:
                System.out.println("无");
        }
    }
}
