package operator;

public class operatordemo3 {
    static void main() {
        //定义变量记录秒数
        int seconds = 3661;

        //计算小时数
        int hours = seconds / 3600;//3661/3600=1......61
        System.out.println(hours);

        //计算分钟数
        //3661-3600=61  61/60=1......1
        int minutes = seconds % 60;//seconds%3600/60=seconds%60
        System.out.println(minutes);
        //计算秒数
        int seconds2 = seconds % 60;
        System.out.println(seconds2);

        //字符串拼接的方式输出结果
        System.out.println(hours + "小时" + minutes + "分钟" + seconds2 + "秒");
    }
}
