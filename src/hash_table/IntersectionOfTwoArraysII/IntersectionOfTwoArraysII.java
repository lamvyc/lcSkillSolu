package hash_table.IntersectionOfTwoArraysII;

import java.util.*;

/**
 * 两个数组的交集 II
 * <p>
 * 给你两个整数数组 nums1 和 nums2，以数组形式返回两数组的交集。
 * 返回结果中每个元素出现的次数，应与元素在两个数组中都出现的次数一致（取较小值）。
 * 可以不考虑输出结果的顺序。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：nums1 = [1,2,2,1], nums2 = [2,2]
 * 输出：[2,2]
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：nums1 = [4,9,5], nums2 = [9,4,9,8,4]
 * 输出：[4,9]
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/intersection-of-two-arrays-ii/">LeetCode 350. 两个数组的交集 II</a>
 */
public class IntersectionOfTwoArraysII {

    /**
     * 计算两个数组的交集（保留重复次数）。
     * <p>
     * 先用 HashMap 统计 nums1 中每个元素的出现次数，
     * 再遍历 nums2，若当前元素计数大于 0，则加入结果并把计数减 1，
     * 从而保证每个元素的次数取两个数组中的较小值。
     * </p>
     *
     * @param nums1 第一个数组
     * @param nums2 第二个数组
     * @return 交集数组（每个元素出现次数取两个数组中的较小值，顺序不限）
     */
    public int[] intersect(int[] nums1, int[] nums2) {
        // 备选思路：先排序再双指针，两指针分别指向两个数组，
        // 相等则加入结果并同时后移，否则较小的那个后移（时间复杂度 O(nlogn)，空间 O(1)）
        /*
          Arrays.sort(nums1);
          Arrays.sort(nums2);
          List<Integer> list = new ArrayList<>();
          int i = 0, j = 0;
          while (i < nums1.length && j < nums2.length) {
              if (nums1[i] == nums2[j]) {
                  list.add(nums1[i]);
                  i++;
                  j++;
              } else if (nums1[i] < nums2[j]) {
                  i++;
              } else {
                  j++;
              }
          }
          int[] result = new int[list.size()];
          for (int k = 0; k < list.size(); k++) {
              result[k] = list.get(k);
          }
          return result;
         */

        // 统计 nums1 中每个元素的出现次数
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums1) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        // 遍历 nums2，命中且还有剩余次数就加入结果
        List<Integer> list = new ArrayList<>();
        for (int num : nums2) {
            int count = countMap.getOrDefault(num, 0);
            if (count > 0) {
                list.add(num);
                // 该元素已被消耗一次，次数减 1
                countMap.put(num, count - 1);
            }
        }

        // 把 List 转换成 int[] 返回
        int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }
        return result;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        IntersectionOfTwoArraysII solution = new IntersectionOfTwoArraysII();

        // 测试用例 1
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};
        System.out.println("Test 1 输入: nums1 = " + Arrays.toString(nums1) + ", nums2 = " + Arrays.toString(nums2));
        System.out.println("Test 1 输出: " + Arrays.toString(solution.intersect(nums1, nums2)));
        // 期望输出: [2, 2]

        // 测试用例 2
        int[] nums3 = {4, 9, 5};
        int[] nums4 = {9, 4, 9, 8, 4};
        System.out.println("Test 2 输入: nums1 = " + Arrays.toString(nums3) + ", nums2 = " + Arrays.toString(nums4));
        System.out.println("Test 2 输出: " + Arrays.toString(solution.intersect(nums3, nums4)));
        // 期望输出: [4, 9]

        // 测试用例 3（边界情况：无交集）
        int[] nums5 = {1, 2, 3};
        int[] nums6 = {4, 5, 6};
        System.out.println("Test 3 输入: nums1 = " + Arrays.toString(nums5) + ", nums2 = " + Arrays.toString(nums6));
        System.out.println("Test 3 输出: " + Arrays.toString(solution.intersect(nums5, nums6)));
        // 期望输出: []

        // 测试用例 4（边界情况：包含重复元素，取较小次数）
        int[] nums7 = {1, 1, 1};
        int[] nums8 = {1, 1};
        System.out.println("Test 4 输入: nums1 = " + Arrays.toString(nums7) + ", nums2 = " + Arrays.toString(nums8));
        System.out.println("Test 4 输出: " + Arrays.toString(solution.intersect(nums7, nums8)));
        // 期望输出: [1, 1]
    }
}
