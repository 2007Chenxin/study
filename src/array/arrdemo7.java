package array;

public class arrdemo7 {
    public static void main(String[] args) {
        /*
        已知数组元素{33，5，22，44，55，33}
        求最大值
        */
        int[] arr = {33, 5, 22, 44, 55, 33};
        // 假设第一个元素最大
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("最大值是：" + max);
    }
}
