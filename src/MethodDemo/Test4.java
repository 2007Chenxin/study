package MethodDemo;

public class Test4 {
    static void main() {
        /*
        给你一个数组num和一个值val,你需要删除数组中所有等于val的元素，并返回删除后的数组长度。


        例如：给定nums=[0, 1 , 2, 2, 3, 0, 4, 2], val=2，函数返回长度为5的数组[0, 1, 3, 0, 4]。原数组的相对顺序应保持不变。
        */
        //
        int[] nums = {0, 1 , 2, 2, 3, 0, 4, 2};
        int val = 2;
        int length = removeElement(nums, val);
        System.out.println(length); // 输出删除后的数组长度
        for (int i = 0; i < length; i++) {
            System.out.print(nums[i] + " "); // 输出删除后的数组元素
        }
    }
    static int removeElement(int[] nums, int val) {
        // 双指针法
        // i指针用于存放非目标值，j指针用于遍历数组
        int i = 0;
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] != val) {
                nums[i] = nums[j];
                i++;
            }
        }
        return i;
    }

}
