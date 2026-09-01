package fordemo;

public class fordemo3 {
    static void main() {
        /*
        需求：求1-5之间的和
        开始条件：1
        结束条件：5
        重复执行的代码：累加
         */
        //定义一个变量sum
        int sum = 0;
        //获取1-5之间的数据，累加到sum
        for(int i = 1; i <= 5; i++) {
            sum += i;
        }
        System.out.println("1-5之间的和是：" + sum);
    }
}
