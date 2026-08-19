package array.MergeSortedArray;

import java.util.*;

/**
 * 合并两个有序数组
 * <p>
 * 给你两个按非递减顺序排列的整数数组 nums1 和 nums2，另有两个整数 m 和 n ，
 * 分别表示 nums1 和 nums2 中的元素数目。请你合并 nums2 到 nums1 中，
 * 使合并后的数组同样按非递减顺序排列。
 * 注意：最终，合并后数组不应由函数返回，而是存储在数组 nums1 中。
 * 为了应对这种情况，nums1 的初始长度为 m + n，其中前 m 个元素表示应合并的元素，
 * 后 n 个元素为 0 ，应忽略。nums2 的长度为 n 。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
 * 输出：[1,2,2,3,5,6]
 * 解释：需要合并 [1,2,3] 和 [2,5,6] 。合并结果是 [1,2,2,3,5,6] 。
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：nums1 = [1], m = 1, nums2 = [], n = 0
 * 输出：[1]
 * 解释：需要合并 [1] 和 [] 。合并结果是 [1] 。
 * </pre>
 *
 * <b>示例 3：</b>
 * <pre>
 * 输入：nums1 = [0], m = 0, nums2 = [1], n = 1
 * 输出：[1]
 * 解释：需要合并的数组是 [] 和 [1] 。合并结果是 [1] 。
 *      因为 nums1 中仅包含 0 ，所以合并结果存放在 nums1[0] 处。
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/merge-sorted-array/">LeetCode 88. 合并两个有序数组</a>
 */
public class MergeSortedArray {

    /**
     * 将 nums2 合并到 nums1 中，使合并后的数组按非递减顺序排列（原地修改 nums1）。
     * <p>
     * 从后往前合并（三指针法）：p1 指向 nums1 有效区的最后一个元素（下标 m-1），
     * p2 指向 nums2 的最后一个元素（下标 n-1），p 指向 nums1 的最后一个位置（下标 m+n-1）。
     * 每次比较 nums1[p1] 与 nums2[p2]，把较大者放到 nums1[p] 并回退对应指针，
     * 直到某一数组被取完；若 nums2 还有剩余，则依次拷贝到 nums1 前部。
     * 从后往前可以避免从前向后覆盖掉 nums1 尚未处理的元素。
     * </p>
     *
     * @param nums1 目标数组，长度为 m + n，前 m 个为有效元素，后 n 个为 0 占位（原地修改）
     * @param m     nums1 中的有效元素数目
     * @param nums2 待合并数组
     * @param n     nums2 中的元素数目
     */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // 三指针初始化：p1 指向 nums1 有效区末尾，p2 指向 nums2 末尾，p 指向 nums1 物理末尾
        int p1 = m - 1;
        int p2 = n - 1;
        int p = m + n - 1;

        // 从后往前比较两个数组末尾的元素，较大者放入 nums1[p]
        while (p1 >= 0 && p2 >= 0) {
            // nums1[p1] 更大：直接放到末尾，p1 与 p 同时前移
            if (nums1[p1] > nums2[p2]) {
                nums1[p] = nums1[p1];
                p1--;
            } else {
                // nums2[p2] 更大或相等：放入 nums2[p2]，p2 与 p 同时前移
                nums1[p] = nums2[p2];
                p2--;
            }
            p--;
        }

        // 若 nums2 还有剩余元素（nums1 已取完），依次拷贝到 nums1 前部
        // 若 nums1 有剩余则无需处理，它们本就在正确位置上
        while (p2 >= 0) {
            nums1[p] = nums2[p2];
            p--;
            p2--;
        }

        /*
         备选思路（从前往后合并 + 临时数组）：
         先复制一份 nums1 前 m 个元素到临时数组 temp，然后用归并双指针
         从头扫描 temp 与 nums2，把较小者依次写回 nums1。需要 O(m) 额外空间，
         不符合"尽可能用 O(1) 空间"的优化要求，仅作对比参考。
         int[] temp = Arrays.copyOf(nums1, m);
         int i = 0, j = 0, k = 0;
         while (i < m && j < n) {
             nums1[k++] = temp[i] <= nums2[j] ? temp[i++] : nums2[j++];
         }
         while (i < m) nums1[k++] = temp[i++];
         while (j < n) nums1[k++] = nums2[j++];
         */
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        MergeSortedArray solution = new MergeSortedArray();

        // 测试用例 1
        int[] nums1a = {1, 2, 3, 0, 0, 0};
        int m1 = 3;
        int[] nums2a = {2, 5, 6};
        int n1 = 3;
        System.out.println("Test 1 输入: nums1 = " + Arrays.toString(nums1a) + ", m = " + m1
                + ", nums2 = " + Arrays.toString(nums2a) + ", n = " + n1);
        solution.merge(nums1a, m1, nums2a, n1);
        System.out.println("Test 1 输出: " + Arrays.toString(nums1a));
        // 期望输出: [1, 2, 2, 3, 5, 6]

        // 测试用例 2（边界情况：nums2 为空）
        int[] nums1b = {1};
        int m2 = 1;
        int[] nums2b = {};
        int n2 = 0;
        System.out.println("Test 2 输入: nums1 = " + Arrays.toString(nums1b) + ", m = " + m2
                + ", nums2 = " + Arrays.toString(nums2b) + ", n = " + n2);
        solution.merge(nums1b, m2, nums2b, n2);
        System.out.println("Test 2 输出: " + Arrays.toString(nums1b));
        // 期望输出: [1]

        // 测试用例 3（边界情况：nums1 有效区为空）
        int[] nums1c = {0};
        int m3 = 0;
        int[] nums2c = {1};
        int n3 = 1;
        System.out.println("Test 3 输入: nums1 = " + Arrays.toString(nums1c) + ", m = " + m3
                + ", nums2 = " + Arrays.toString(nums2c) + ", n = " + n3);
        solution.merge(nums1c, m3, nums2c, n3);
        System.out.println("Test 3 输出: " + Arrays.toString(nums1c));
        // 期望输出: [1]

        // 测试用例 4（nums1 元素全部小于 nums2）
        int[] nums1d = {1, 2, 3, 0, 0, 0};
        int m4 = 3;
        int[] nums2d = {4, 5, 6};
        int n4 = 3;
        System.out.println("Test 4 输入: nums1 = " + Arrays.toString(nums1d) + ", m = " + m4
                + ", nums2 = " + Arrays.toString(nums2d) + ", n = " + n4);
        solution.merge(nums1d, m4, nums2d, n4);
        System.out.println("Test 4 输出: " + Arrays.toString(nums1d));
        // 期望输出: [1, 2, 3, 4, 5, 6]

        // 测试用例 5（nums1 元素全部大于 nums2）
        int[] nums1e = {4, 5, 6, 0, 0, 0};
        int m5 = 3;
        int[] nums2e = {1, 2, 3};
        int n5 = 3;
        System.out.println("Test 5 输入: nums1 = " + Arrays.toString(nums1e) + ", m = " + m5
                + ", nums2 = " + Arrays.toString(nums2e) + ", n = " + n5);
        solution.merge(nums1e, m5, nums2e, n5);
        System.out.println("Test 5 输出: " + Arrays.toString(nums1e));
        // 期望输出: [1, 2, 3, 4, 5, 6]

        // 测试用例 6（含相等元素）
        int[] nums1f = {1, 2, 2, 0, 0, 0};
        int m6 = 3;
        int[] nums2f = {2, 3, 4};
        int n6 = 3;
        System.out.println("Test 6 输入: nums1 = " + Arrays.toString(nums1f) + ", m = " + m6
                + ", nums2 = " + Arrays.toString(nums2f) + ", n = " + n6);
        solution.merge(nums1f, m6, nums2f, n6);
        System.out.println("Test 6 输出: " + Arrays.toString(nums1f));
        // 期望输出: [1, 2, 2, 2, 3, 4]
    }
}

/**
 * 三指针合并要点：
 * | 指针 | 含义                          | 初始位置    | 移动时机                |
 * | -- | --------------------------- | ------- | ------------------- |
 * | p1 | nums1 有效区的扫描指针               | m - 1   | 取走 nums1 的元素时前移       |
 * | p2 | nums2 的扫描指针                  | n - 1   | 取走 nums2 的元素时前移       |
 * | p  | nums1 物理数组的写入位置（从尾到头）      | m+n-1   | 每次写入后前移             |
 *
 * 为什么从后往前？因为 nums1 尾部是空的 0 占位，从后往前写不会覆盖
 * 尚未处理的 nums1 有效元素，从而做到 O(1) 额外空间。
 *
 * 时间复杂度 O(m + n)：每个元素最多被比较、写入一次。
 * 空间复杂度 O(1)：只使用了三个指针，没有申请额外数组。
 * */
