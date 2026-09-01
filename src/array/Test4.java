package array;

public class Test4 {
    public static void main(String[] args) {
        //递增一个有序的数组；去除其中重复的元素
        int[] arr = {1, 1, 2 , 2, 2 , 2 , 3, 3, 3, 3};
        //1.定义两个指针
        int slow = 0;
        int fast = 0;
        //利用循环不断移动快慢针，找不重复的元素
        while (fast < arr.length) {
            if (arr[slow] != arr[fast]) {
                slow++;
                arr[slow] = arr[fast];
            }else {
                fast++;
            }
        }
        for (int i = 0; i <= slow; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
