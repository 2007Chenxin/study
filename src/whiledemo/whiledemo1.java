package whiledemo;

public class whiledemo1 {
    static void main() {
        /*
        利用while循环，实现游戏中连续跳跃10次，用输出语句模拟跳跃的逻辑
        格式：
        初始化语句;
        while(条件判断语句) {
            //循环体
            //条件控制语句
        }
         */
        int i=1;
        while (i<=10){
            System.out.println("游戏人物跳跃"+i+"次");
            i++;
        }
    }
}
