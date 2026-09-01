package switchdemo;

public class switchdemo4 {
    static void main() {
        /*
        case穿透：如果在执行case 1时，没有break，则会继续执行case 2，case 3，直到遇到break或者运行结束为止为止*/
        int number = 1;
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

