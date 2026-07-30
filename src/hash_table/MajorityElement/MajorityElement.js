/**
 * 多数元素
 *
 * 给定一个大小为 n 的数组 nums ，返回其中的多数元素。
 * 多数元素是指在数组中出现次数 大于 ⌊ n/2 ⌋ 的元素。
 *
 * 你可以假设数组是非空的，并且给定的数组总是存在多数元素。
 *
 * 示例 1：
 *   输入：nums = [3,2,3]
 *   输出：3
 *
 * 示例 2：
 *   输入：nums = [2,2,1,1,1,2,2]
 *   输出：2
 *
 * @param {number[]} nums 整数数组
 * @returns {number} 多数元素
 */
function majorityElement(nums) {
    // 哈希表：遍历数组统计每个数字的出现次数，当某个数字的出现次数超过 n/2 时即为答案
    const countMap = new Map();
    const n = nums.length;

    for (const num of nums) {
        countMap.set(num, (countMap.get(num) || 0) + 1);

        if (countMap.get(num) > Math.floor(n / 2)) {
            return num;
        }
    }

    // 题目保证一定存在多数元素，所以不会走到这里
    return -1;
}

// ===== 测试入口 =====

// 测试用例 1
const nums1 = [3, 2, 3];
console.log("Test 1:", JSON.stringify(majorityElement(nums1)));
// 期望输出: 3

// 测试用例 2
const nums2 = [2, 2, 1, 1, 1, 2, 2];
console.log("Test 2:", JSON.stringify(majorityElement(nums2)));
// 期望输出: 2