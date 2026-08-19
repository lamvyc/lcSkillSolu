package array.RemoveDuplicatesFromSortedArray;

import java.util.*;

/**
 * 删除有序数组中的重复项
 * <p>
 * 给你一个非严格递增排列的数组 nums ，请你原地删除重复出现的元素，
 * 使每个元素只出现一次 ，返回删除后数组的新长度 k 。元素的相对顺序应保持一致。
 * 不要使用额外的数组空间，你必须在原地修改输入数组并在使用 O(1) 额外空间的条件下完成。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：nums = [1,1,2]
 * 输出：2，nums = [1,2,_]
 * 解释：函数应该返回新的长度 2 ，并且原数组 nums 的前两个元素被修改为 1, 2 。
 *      不需要考虑数组中超出新长度后面的元素。
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：nums = [0,0,1,1,1,2,2,3,3,4]
 * 输出：5，nums = [0,1,2,3,4]
 * 解释：函数应该返回新的长度 5 ，并且原数组 nums 的前五个元素被修改为 0, 1, 2, 3, 4 。
 *      不需要考虑数组中超出新长度后面的元素。
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/remove-duplicates-from-sorted-array/">LeetCode 26. 删除有序数组中的重复项</a>
 */
public class RemoveDuplicatesFromSortedArray {

    /**
     * 原地删除有序数组中的重复项，返回新长度。
     * <p>
     * 快慢指针法：慢指针 slow 指向"下一个不重复元素要放置的位置"，
     * 快指针 fast 负责遍历整个数组。由于数组是非严格递增的，
     * 当 nums[fast] != nums[slow] 时说明遇到了新的不重复元素，
     * 此时 slow 前移一位并把 nums[fast] 复制到 nums[slow] 上。
     * 遍历结束后 [0, slow] 区间内即为去重后的结果，返回 slow + 1 即为新长度。
     * </p>
     *
     * @param nums 非严格递增排列的整数数组（原地修改）
     * @return 删除重复项后数组的新长度 k
     */
    public int removeDuplicates(int[] nums) {
        // 空数组直接返回 0，无需处理
        if (nums.length == 0) {
            return 0;
        }

        // 慢指针 slow 初始指向第 0 个元素，它始终指向"最后一个不重复元素"所在的位置
        int slow = 0;

        // 快指针 fast 从第 1 个元素开始向后遍历
        for (int fast = 1; fast < nums.length; fast++) {
            // 遇到与 nums[slow] 不同的元素，说明出现了一个新的不重复元素
            if (nums[fast] != nums[slow]) {
                // slow 前移一位，指向下一个要放置的位置
                slow++;
                // 把新元素复制到 slow 指向的位置，完成"去重"
                nums[slow] = nums[fast];
            }
            // 若相等则跳过，fast 继续向后扫描
        }

        // slow 是最后一个不重复元素的下标，新长度为 slow + 1
        return slow + 1;

        /*
         备选思路（覆盖 + 补位法）：
         先用同样的快慢指针逻辑把不重复元素依次写到数组前部，
         再根据返回的新长度把数组末尾多余部分清零，两阶段完成"物理删除"。
         int slow = 0;
         for (int fast = 0; fast < nums.length; fast++) {
             if (nums[fast] != nums[slow]) {
                 slow++;
                 nums[slow] = nums[fast];
             }
         }
         int k = slow + 1;
         for (int i = k; i < nums.length; i++) {
             nums[i] = 0;
         }
         return k;
         */
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        RemoveDuplicatesFromSortedArray solution = new RemoveDuplicatesFromSortedArray();

        // 测试用例 1
        int[] nums1 = {1, 1, 2};
        System.out.println("Test 1 输入: " + Arrays.toString(nums1));
        int k1 = solution.removeDuplicates(nums1);
        System.out.println("Test 1 输出: k = " + k1 + ", 前 k 个元素 = " + Arrays.toString(Arrays.copyOf(nums1, k1)));
        // 期望输出: k = 2, 前 k 个元素 = [1, 2]

        // 测试用例 2
        int[] nums2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        System.out.println("Test 2 输入: " + Arrays.toString(nums2));
        int k2 = solution.removeDuplicates(nums2);
        System.out.println("Test 2 输出: k = " + k2 + ", 前 k 个元素 = " + Arrays.toString(Arrays.copyOf(nums2, k2)));
        // 期望输出: k = 5, 前 k 个元素 = [0, 1, 2, 3, 4]

        // 测试用例 3（边界情况：单元素数组）
        int[] nums3 = {1};
        System.out.println("Test 3 输入: " + Arrays.toString(nums3));
        int k3 = solution.removeDuplicates(nums3);
        System.out.println("Test 3 输出: k = " + k3 + ", 前 k 个元素 = " + Arrays.toString(Arrays.copyOf(nums3, k3)));
        // 期望输出: k = 1, 前 k 个元素 = [1]

        // 测试用例 4（边界情况：空数组）
        int[] nums4 = {};
        System.out.println("Test 4 输入: " + Arrays.toString(nums4));
        int k4 = solution.removeDuplicates(nums4);
        System.out.println("Test 4 输出: k = " + k4);
        // 期望输出: k = 0

        // 测试用例 5（全部相同元素）
        int[] nums5 = {7, 7, 7, 7};
        System.out.println("Test 5 输入: " + Arrays.toString(nums5));
        int k5 = solution.removeDuplicates(nums5);
        System.out.println("Test 5 输出: k = " + k5 + ", 前 k 个元素 = " + Arrays.toString(Arrays.copyOf(nums5, k5)));
        // 期望输出: k = 1, 前 k 个元素 = [7]

        // 测试用例 6（无重复元素）
        int[] nums6 = {1, 2, 3, 4};
        System.out.println("Test 6 输入: " + Arrays.toString(nums6));
        int k6 = solution.removeDuplicates(nums6);
        System.out.println("Test 6 输出: k = " + k6 + ", 前 k 个元素 = " + Arrays.toString(Arrays.copyOf(nums6, k6)));
        // 期望输出: k = 4, 前 k 个元素 = [1, 2, 3, 4]
    }
}

/**
 * 快慢指针要点：
 * | 指针      | 含义                                  | 初始位置         | 移动时机               |
 * | ------- | ----------------------------------- | ------------ | ------------------ |
 * | slow    | 最后一个不重复元素的下标                      | 0            | 遇到新元素时先 ++ 再写入      |
 * | fast    | 正在扫描的元素下标                          | 1            | 每轮循环都向后移动           |
 * | 结果区间   | [0, slow]，长度 = slow + 1            |              |                    |
 *
 * 时间复杂度 O(n)：快指针只遍历数组一遍。
 * 空间复杂度 O(1)：只使用了两个指针，符合题目"原地、O(1) 额外空间"的要求。
 * */
