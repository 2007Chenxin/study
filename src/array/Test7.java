package array;

public class Test7 {
    static void main() {
        /*
        给定一个递增的有序数组和一个目标值，打印其索引，如果目标不存在数组中，打印应插入的索引。
         */
        int arr []={1,3,5,7,9};
        int target = 10;
        int result = arr.length;//默认结果为数组长度，即目标值比所有元素都大
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                result = i;
                break;
            } else if (arr[i] > target) {
                result = i;
                break;
            }
        }
        System.out.println(result);
    }
}
