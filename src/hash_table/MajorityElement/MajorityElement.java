package hash_table.MajorityElement;

import java.util.*;

/**
 * 多数元素
 * <p>
 * 给定一个大小为 n 的数组 nums ，返回其中的多数元素。
 * 多数元素是指在数组中出现次数 大于 ⌊ n/2 ⌋ 的元素。
 * </p>
 * <p>
 * 你可以假设数组是非空的，并且给定的数组总是存在多数元素。
 * </p>
 */
class MajorityElement {

    /**
     * 返回数组中的多数元素（出现次数超过 n/2 的元素）。
     * <p>
     * <b>示例 1：</b>
     * <pre>
     * 输入：nums = [3,2,3]
     * 输出：3
     * </pre>
     *
     * <b>示例 2：</b>
     * <pre>
     * 输入：nums = [2,2,1,1,1,2,2]
     * 输出：2
     * </pre>
     *
     * @param nums 整数数组
     * @return 多数元素（题目保证一定存在）
     */
    public int majorityElement(int[] nums) {
        // 哈希表：遍历数组统计每个数字的出现次数，当某个数字的出现次数超过 n/2 时即为答案
        Map<Integer, Integer> countMap = new HashMap<>();
        int n = nums.length;

        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);

            if (countMap.get(num) > n / 2) {
                return num;
            }
        }

        // 题目保证一定存在多数元素，所以不会走到这里
        return -1;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        MajorityElement s = new MajorityElement();

        // 测试用例 1
        int[] nums1 = {3, 2, 3};
        System.out.println("Test 1: " + s.majorityElement(nums1));
        // 期望输出: 3

        // 测试用例 2
        int[] nums2 = {2, 2, 1, 1, 1, 2, 2};
        System.out.println("Test 2: " + s.majorityElement(nums2));
        // 期望输出: 2
    }
}