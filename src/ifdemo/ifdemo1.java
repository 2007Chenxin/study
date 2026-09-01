package ifdemo;

public class ifdemo1 {
    static void main() {
        /*定义一个变量表示人的体温，对体温进行判断是否大于等于38度，如果超过打印语音警告*/

        //定义一个变量表示人的体温，38.5
        double temperature = 37.5;
        //对体温进行判断
        if (temperature >= 38.0){
            System.out.println("体温超过38度，请注意休息！");
        }
        else{
            System.out.println("体温正常！");
        }
    }
}
