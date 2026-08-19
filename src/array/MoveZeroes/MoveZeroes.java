package array.MoveZeroes;

import java.util.*;

/**
 * 移动零
 * <p>
 * 给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。
 * 请注意，必须在不复制数组的情况下原地对数组进行操作。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：nums = [0,1,0,3,12]
 * 输出：[1,3,12,0,0]
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：nums = [0]
 * 输出：[0]
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/move-zeroes/">LeetCode 283. 移动零</a>
 */
public class MoveZeroes {

    /**
     * 将所有 0 移动到数组末尾，保持非零元素相对顺序（原地修改）。
     * <p>
     * 快慢指针法：慢指针 slow 指向下一个非零元素应放置的位置，
     * 快指针 fast 从头遍历数组；当 nums[fast] != 0 时，
     * 把 nums[fast] 与 nums[slow] 交换（或赋值），然后 slow++。
     * 遍历结束后，所有非零元素已按原顺序排列在数组前部，剩余位置自然都是 0。
     * </p>
     *
     * @param nums 需要原地修改的整数数组
     */
    public void moveZeroes(int[] nums) {
        // 慢指针 slow 指向下一个非零元素应放置的位置，初始为 0
        int slow = 0;

        // 快指针 fast 从头遍历整个数组
        for (int fast = 0; fast < nums.length; fast++) {
            // 遇到非零元素：把它交换到 slow 指向的位置，然后 slow 前移
            if (nums[fast] != 0) {
                // 交换 nums[slow] 与 nums[fast]，保证非零元素依次就位
                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;
                slow++;
            }
            // 遇到 0 则跳过，fast 继续向后扫描
        }
        // 遍历结束后，[0, slow) 是非零元素，[slow, 末尾) 全部为 0

        /*
         备选思路（先覆盖后补零）：
         与交换法不同，这里快指针把非零元素直接覆盖到前部，最后再把
         数组尾部剩余位置统一补 0。少一次交换开销，同样满足原地要求。
         int slow = 0;
         for (int fast = 0; fast < nums.length; fast++) {
             if (nums[fast] != 0) {
                 nums[slow++] = nums[fast];
             }
         }
         while (slow < nums.length) {
             nums[slow++] = 0;
         }
         */
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        MoveZeroes solution = new MoveZeroes();

        // 测试用例 1
        int[] nums1 = {0, 1, 0, 3, 12};
        System.out.println("Test 1 输入: " + Arrays.toString(nums1));
        solution.moveZeroes(nums1);
        System.out.println("Test 1 输出: " + Arrays.toString(nums1));
        // 期望输出: [1, 3, 12, 0, 0]

        // 测试用例 2（边界情况：单元素数组且为 0）
        int[] nums2 = {0};
        System.out.println("Test 2 输入: " + Arrays.toString(nums2));
        solution.moveZeroes(nums2);
        System.out.println("Test 2 输出: " + Arrays.toString(nums2));
        // 期望输出: [0]

        // 测试用例 3（边界情况：无 0）
        int[] nums3 = {1, 2, 3};
        System.out.println("Test 3 输入: " + Arrays.toString(nums3));
        solution.moveZeroes(nums3);
        System.out.println("Test 3 输出: " + Arrays.toString(nums3));
        // 期望输出: [1, 2, 3]

        // 测试用例 4（边界情况：全部为 0）
        int[] nums4 = {0, 0, 0};
        System.out.println("Test 4 输入: " + Arrays.toString(nums4));
        solution.moveZeroes(nums4);
        System.out.println("Test 4 输出: " + Arrays.toString(nums4));
        // 期望输出: [0, 0, 0]

        // 测试用例 5（边界情况：空数组）
        int[] nums5 = {};
        System.out.println("Test 5 输入: " + Arrays.toString(nums5));
        solution.moveZeroes(nums5);
        System.out.println("Test 5 输出: " + Arrays.toString(nums5));
        // 期望输出: []

        // 测试用例 6（零散分布在首尾之间）
        int[] nums6 = {0, 0, 1};
        System.out.println("Test 6 输入: " + Arrays.toString(nums6));
        solution.moveZeroes(nums6);
        System.out.println("Test 6 输出: " + Arrays.toString(nums6));
        // 期望输出: [1, 0, 0]
    }
}

/**
 * 快慢指针要点：
 * | 指针   | 含义                     | 初始位置 | 移动时机          |
 * | ---- | ---------------------- | ---- | ------------- |
 * | slow | 下一个非零元素应放置的位置         | 0    | 每放入一个非零元素后前移  |
 * | fast | 正在扫描的元素下标             | 0    | 每轮循环都向后移动      |
 * | 结果区间 | [0, slow) 非零，[slow, 末尾) 全为 0 |      |              |
 *
 * 时间复杂度 O(n)：快指针只遍历数组一遍。
 * 空间复杂度 O(1)：只使用了两个指针，符合题目"原地、不能拷贝额外数组"的要求。
 * */
