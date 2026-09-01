package array;

public class Test5 {
    static void main() {
        /*
        给定一个整数数组nums和一个整数目标值target，请你在该数组中找出 和为目标值target 的那 两个 整数，并返回它们的数组下标。
        无需考虑效率问题，两层循环即可完成
        要求1：只要输出第一对满足情况的情况
        要求2：输出所有满足情况的情况
         */
        int[] nums = {3, 2, 4};
        int target = 6;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    System.out.println(i + " " + j);
                }
            }
        }
    }
}
