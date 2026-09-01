package MethodDemo;

import java.util.Random;

/**
 * 获取10个1~10的不重复随机数，存入数组并打印
 * 思路：生成随机数后，调用contains方法判断是否已存在，
 *       不存在则存入数组，存在则重新生成，直到数组填满
 */
/**
 * 获取10个1~10的不重复随机数，存入数组并打印
 * 思路：生成随机数后，调用contains方法判断是否已存在，
 *       不存在则存入数组，存在则重新生成，直到数组填满
 */
public class MethDemo2 {
    public static void main(String[] args) {
        // 获取10个1~10的随机数，存入数组，保证不重复
        // 创建长度为10的数组
        int[] arr = new int[10];
        // 创建Random对象，用于生成随机数
        Random r = new Random();

        // 循环生成随机数，直到数组填满
        // i表示数组当前要填入的索引位置
        for (int i = 0; i < arr.length; ) {
            // 生成1~10的随机数（nextInt(10)返回0~9，+1后为1~10）
            int num = r.nextInt(10) + 1;
            // 如果数组中不存在该随机数，则存入并移动到下一个索引
            if (!contains(arr, num)) {
                arr[i] = num;  // 将不重复的随机数存入数组
                i++;           // 只有存入成功，索引才前进
            }
            // 若已存在，i不变，重新生成随机数再判断
        }
        // 遍历数组，打印所有不重复的随机数
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    // 判断数组中是否已存在指定数值
    // 参数：arr-待判断的数组，num-要查找的数值
    // 返回值：存在返回true，不存在返回false
    public static boolean contains(int[] arr, int num) {
        // 遍历数组，逐一比较每个元素
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                return true;  // 找到相同值，说明已存在，返回true
            }
        }
        // 循环结束仍未找到，说明该数值不存在
        return false;
    }
}
