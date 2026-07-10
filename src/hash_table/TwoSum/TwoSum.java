package hash_table.TwoSum;

import java.util.*;

/**
 * 两数之和
 * <p>
 * 给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出
 * 和为目标值 target 的那两个整数，并返回它们的数组下标。
 * </p>
 *
 */
class TwoSum {

    /**
     * 在数组中找出和为目标值的两个整数，并返回它们的下标。
     * <p>
     * 你可以假设每种输入只会对应一个答案，并且你不能使用两次相同的元素。
     * 你可以按任意顺序返回答案。
     * </p>
     *
     * <p><b>示例 1：</b></p>
     * <pre>
     * 输入：nums = [2,7,11,15], target = 9
     * 输出：[0,1]
     * 解释：因为 nums[0] + nums[1] == 9，返回 [0, 1]。
     * </pre>
     *
     * <p><b>示例 2：</b></p>
     * <pre>
     * 输入：nums = [3,2,4], target = 6
     * 输出：[1,2]
     * </pre>
     *
     * <p><b>示例 3：</b></p>
     * <pre>
     * 输入：nums = [3,3], target = 6
     * 输出：[0,1]
     * </pre>
     *
     * @param nums   整数数组
     * @param target 目标值
     * @return 包含两个下标的数组，表示和为 target 的两个元素的位置；
     * 若不存在则返回空数组（按题目假设，一定会存在一个答案）
     */
    public int[] twoSum(int[] nums, int target) {
        // 暴力：让数组里的每一个数字，都去和它后面的所有数字挨个相加，直到凑出目标值为止
        /*
          for (int i = 0; i < nums.length; i++) {
              for (int j = i + 1; j < nums.length; j++) {
                  if (nums[i] + nums[j] == target) {
                      return new int[]{i, j};
                  }
              }
          }
         */

        // 哈希表：边遍历边记录，每次用目标值减去当前数，看差值在不在记录里，有就返回，没有就存起来。
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];

            if (map.containsKey(target - num)) {
                return new int[]{map.get(target - num), i};
            }

            map.put(num, i);
        }


        return new int[0];
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        TwoSum s = new TwoSum();

        // 测试用例 1
        int[] nums1 = {2, 7, 11, 15};
        int target1 = 9;
        System.out.println("Test 1: " + Arrays.toString(s.twoSum(nums1, target1)));
        // 期望输出: [0, 1]

        // 测试用例 2
        int[] nums2 = {3, 2, 4};
        int target2 = 6;
        System.out.println("Test 2: " + Arrays.toString(s.twoSum(nums2, target2)));
        // 期望输出: [1, 2]

        // 测试用例 3
        int[] nums3 = {3, 3};
        int target3 = 6;
        System.out.println("Test 3: " + Arrays.toString(s.twoSum(nums3, target3)));
        // 期望输出: [0, 1]
    }
}