package switchdemo;

public class switchdemo3 {
    static void main() {
        /*default的位置和省略
        * 1.default的位置：可以放在 anywhere
        * 2.default可以省略，但此时如果所有的case都不匹配，则没有输出结果
        * */
        int week = 3;
        switch (week) {
            case 1:
                System.out.println("星期一");
                break;
            case 2:
                System.out.println("星期二");
                break;
            case 3:
                System.out.println("星期三");
                break;
            case 4:
                System.out.println("星期四");
                break;
            case 5:
                System.out.println("星期五");
                break;
            case 6:
                System.out.println("星期六");
                break;
            case 7:
                System.out.println("星期日");
                break;
            default:
                System.out.println("无");
        }
    }
}
