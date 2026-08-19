package hash_table.IntersectionOfTwoArrays;

import java.util.*;

/**
 * 两个数组的交集
 * <p>
 * 给定两个数组 nums1 和 nums2，返回它们的交集。输出结果中的每个元素一定是唯一的。
 * 可以不考虑输出结果的顺序。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：nums1 = [1,2,2,1], nums2 = [2,2]
 * 输出：[2]
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：nums1 = [4,9,5], nums2 = [9,4,9,8,4]
 * 输出：[9,4]（[4,9] 也正确）
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/intersection-of-two-arrays/">LeetCode 349. 两个数组的交集</a>
 */
public class IntersectionOfTwoArrays {

    /**
     * 计算两个数组的交集（结果去重）。
     * <p>
     * 先把 nums1 的所有元素放入 HashSet，再遍历 nums2，
     * 若当前元素在集合中且尚未加入过结果，则加入结果集，最后转成 int[] 返回。
     * </p>
     *
     * @param nums1 第一个数组
     * @param nums2 第二个数组
     * @return 交集数组（每个元素唯一，顺序不限）
     */
    public int[] intersection(int[] nums1, int[] nums2) {
        // 用 set1 记录 nums1 中出现过的元素
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }

        // resultSet 收集交集元素，天然去重
        Set<Integer> resultSet = new HashSet<>();
        for (int num : nums2) {
            // 当前元素在 nums1 中出现过，则加入结果集
            if (set1.contains(num)) {
                resultSet.add(num);
            }
        }

        // 把结果集转换成 int[] 返回
        int[] result = new int[resultSet.size()];
        int index = 0;
        for (int num : resultSet) {
            result[index++] = num;
        }
        return result;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        IntersectionOfTwoArrays solution = new IntersectionOfTwoArrays();

        // 测试用例 1
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};
        System.out.println("Test 1 输入: nums1 = " + Arrays.toString(nums1) + ", nums2 = " + Arrays.toString(nums2));
        System.out.println("Test 1 输出: " + Arrays.toString(solution.intersection(nums1, nums2)));
        // 期望输出: [2]

        // 测试用例 2
        int[] nums3 = {4, 9, 5};
        int[] nums4 = {9, 4, 9, 8, 4};
        System.out.println("Test 2 输入: nums1 = " + Arrays.toString(nums3) + ", nums2 = " + Arrays.toString(nums4));
        System.out.println("Test 2 输出: " + Arrays.toString(solution.intersection(nums3, nums4)));
        // 期望输出: [9, 4]（顺序不限）

        // 测试用例 3（边界情况：无交集）
        int[] nums5 = {1, 2, 3};
        int[] nums6 = {4, 5, 6};
        System.out.println("Test 3 输入: nums1 = " + Arrays.toString(nums5) + ", nums2 = " + Arrays.toString(nums6));
        System.out.println("Test 3 输出: " + Arrays.toString(solution.intersection(nums5, nums6)));
        // 期望输出: []

        // 测试用例 4（边界情况：两个空数组）
        int[] nums7 = {};
        int[] nums8 = {};
        System.out.println("Test 4 输入: nums1 = " + Arrays.toString(nums7) + ", nums2 = " + Arrays.toString(nums8));
        System.out.println("Test 4 输出: " + Arrays.toString(solution.intersection(nums7, nums8)));
        // 期望输出: []
    }
}
