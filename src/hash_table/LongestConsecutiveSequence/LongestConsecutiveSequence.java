package hash_table.LongestConsecutiveSequence;

import java.util.*;

/**
 * 最长连续序列
 * <p>
 * 给定一个未排序的整数数组 nums，找出数字连续的最长序列（不要求序列元素在原数组中连续）的长度。
 * 请你设计并实现时间复杂度为 O(n) 的算法解决此问题。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：nums = [100,4,200,1,3,2]
 * 输出：4
 * 解释：最长数字连续序列是 [1, 2, 3, 4]，它的长度为 4。
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：nums = [0,3,7,2,5,8,4,6,0,1]
 * 输出：9
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/longest-consecutive-sequence/">LeetCode 128. 最长连续序列</a>
 */
public class LongestConsecutiveSequence {

    /**
     * 找出数字连续的最长序列的长度。
     * <p>
     * 把所有元素放入 HashSet 去重。遍历每个元素，只有当 num - 1 不在集合中时，
     * 才把 num 当作序列起点向后连续计数，从而保证每个序列只被统计一次，整体 O(n)。
     * </p>
     *
     * @param nums 未排序的整数数组
     * @return 最长连续序列的长度
     */
    public int longestConsecutive(int[] nums) {
        // 把元素放入 HashSet，去重并支持 O(1) 的包含判断
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        // 记录最长连续序列的长度
        int longest = 0;

        // 遍历每个元素
        for (int num : set) {
            // 只有当 num - 1 不在集合中时，num 才是某个连续序列的起点，
            // 这样每个序列只会从起点统计一次，保证 O(n)
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentLen = 1;

                // 从起点向后连续计数
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentLen++;
                }

                // 更新最长长度
                longest = Math.max(longest, currentLen);
            }
        }

        return longest;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        LongestConsecutiveSequence solution = new LongestConsecutiveSequence();

        // 测试用例 1
        int[] nums1 = {100, 4, 200, 1, 3, 2};
        System.out.println("Test 1 输入: " + Arrays.toString(nums1));
        System.out.println("Test 1 输出: " + solution.longestConsecutive(nums1));
        // 期望输出: 4

        // 测试用例 2
        int[] nums2 = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        System.out.println("Test 2 输入: " + Arrays.toString(nums2));
        System.out.println("Test 2 输出: " + solution.longestConsecutive(nums2));
        // 期望输出: 9

        // 测试用例 3（边界情况：空数组）
        int[] nums3 = {};
        System.out.println("Test 3 输入: " + Arrays.toString(nums3));
        System.out.println("Test 3 输出: " + solution.longestConsecutive(nums3));
        // 期望输出: 0

        // 测试用例 4（边界情况：单元素数组）
        int[] nums4 = {1};
        System.out.println("Test 4 输入: " + Arrays.toString(nums4));
        System.out.println("Test 4 输出: " + solution.longestConsecutive(nums4));
        // 期望输出: 1

        // 测试用例 5（边界情况：重复元素）
        int[] nums5 = {1, 1, 1};
        System.out.println("Test 5 输入: " + Arrays.toString(nums5));
        System.out.println("Test 5 输出: " + solution.longestConsecutive(nums5));
        // 期望输出: 1
    }
}
