package MethodDemo;

public class methodDemo3 {
    static void main() {
        /*
        定义一个方法，遍历数组
        遍历格式：[元素1，元素2，元素3，...，元素n]
        */
        // 定义一个数组
        int[] arr = {1, 2, 3, 4, 5};
        // 调用方法
        printArr(arr);
    }
    //定义一个方法，遍历数组
    //没有返回值类型，不需要把结果返回给上面的调用处，此时的返回值类型为void
    public static void printArr(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.print(arr[i]);
            } else {
                System.out.print(arr[i] + "，");
            }
        }
        System.out.println("]");
    }
}
