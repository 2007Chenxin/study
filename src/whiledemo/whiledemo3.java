package whiledemo;

public class whiledemo3 {
    static void main() {
        /*
        世界最高峰是珠穆朗玛峰，位于中国和尼泊尔边境，高度为8848米=8848860毫米
        假如一张纸厚度0.1毫米
        请问该纸张折叠多少次后，高度会等于珠穆朗玛峰？
        */

        //定义变量表示折叠次数
        int count = 0;
        //定义变量表示纸张厚度
        double thickness = 0.1;
        //定义变量表示珠穆朗玛峰高度
        double mountEverest = 8848860;
        while (thickness < mountEverest) {
            thickness *= 2;
            count++;
        }
        System.out.println(count);
    }
}
