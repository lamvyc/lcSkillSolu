package hash_table.ContainsDuplicate;

import java.util.*;

/**
 * 存在重复元素
 * <p>
 * 给你一个整数数组 nums。如果任一值在数组中出现至少两次，返回 true；
 * 如果数组中每个元素互不相同，返回 false。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：nums = [1,2,3,1]
 * 输出：true
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：nums = [1,2,3,4]
 * 输出：false
 * </pre>
 *
 * <b>示例 3：</b>
 * <pre>
 * 输入：nums = [1,1,1,3,3,4,3,2,4,2]
 * 输出：true
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/contains-duplicate/">LeetCode 217. 存在重复元素</a>
 */
public class ContainsDuplicate {

    /**
     * 判断数组中是否存在重复元素。
     * <p>
     * 使用 HashSet 边遍历边 add：add 返回 false 说明该元素已经出现过，直接返回 true；
     * 遍历结束仍无重复则返回 false。
     * </p>
     *
     * @param nums 整数数组
     * @return 存在重复元素返回 true，否则返回 false
     */
    public boolean containsDuplicate(int[] nums) {
        // 备选思路：先对数组排序，再检查相邻元素是否相等（时间复杂度 O(nlogn)，空间 O(1)）
        /*
          Arrays.sort(nums);
          for (int i = 1; i < nums.length; i++) {
              if (nums[i] == nums[i - 1]) {
                  return true;
              }
          }
          return false;
         */

        // HashSet 记录已经出现过的元素
        Set<Integer> set = new HashSet<>();

        // 边遍历边 add，add 返回 false 说明该元素已存在，即出现重复
        // 具体规则：
        // 返回 true：当集合中不存在该元素时，成功添加，返回 true。
        // 返回 false：当集合中已经存在该元素时（根据 equals 和 hashCode 判断），添加失败，返回 false。
        for (int num : nums) {
            if (!set.add(num)) {
                return true;
            }
        }

        // 所有元素都互不相同
        return false;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        ContainsDuplicate solution = new ContainsDuplicate();

        // 测试用例 1
        int[] nums1 = {1, 2, 3, 1};
        System.out.println("Test 1 输入: " + Arrays.toString(nums1));
        System.out.println("Test 1 输出: " + solution.containsDuplicate(nums1));
        // 期望输出: true

        // 测试用例 2
        int[] nums2 = {1, 2, 3, 4};
        System.out.println("Test 2 输入: " + Arrays.toString(nums2));
        System.out.println("Test 2 输出: " + solution.containsDuplicate(nums2));
        // 期望输出: false

        // 测试用例 3
        int[] nums3 = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        System.out.println("Test 3 输入: " + Arrays.toString(nums3));
        System.out.println("Test 3 输出: " + solution.containsDuplicate(nums3));
        // 期望输出: true

        // 测试用例 4（边界情况：空数组）
        int[] nums4 = {};
        System.out.println("Test 4 输入: " + Arrays.toString(nums4));
        System.out.println("Test 4 输出: " + solution.containsDuplicate(nums4));
        // 期望输出: false

        // 测试用例 5（边界情况：单元素数组）
        int[] nums5 = {5};
        System.out.println("Test 5 输入: " + Arrays.toString(nums5));
        System.out.println("Test 5 输出: " + solution.containsDuplicate(nums5));
        // 期望输出: false
    }
}
