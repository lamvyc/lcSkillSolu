/**
 * 两数之和
 *
 * 给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出
 * 和为目标值 target 的那两个整数，并返回它们的数组下标。
 *
 * 示例 1：
 *   输入：nums = [2,7,11,15], target = 9
 *   输出：[0,1]
 *   解释：因为 nums[0] + nums[1] == 9，返回 [0, 1]。
 *
 * 示例 2：
 *   输入：nums = [3,2,4], target = 6
 *   输出：[1,2]
 *
 * 示例 3：
 *   输入：nums = [3,3], target = 6
 *   输出：[0,1]
 *
 * @param {number[]} nums 整数数组
 * @param {number} target 目标值
 * @returns {number[]} 包含两个下标的数组；若不存在则返回空数组
 */
function twoSum(nums, target) {
    // 哈希表：边遍历边记录，每次用目标值减去当前数，看差值在不在记录里，有就返回，没有就存起来。
    const map = new Map();

    for (let i = 0; i < nums.length; i++) {
        const num = nums[i];

        if (map.has(target - num)) {
            return [map.get(target - num), i];
        }

        map.set(num, i);
    }

    return [];
}

// ===== 测试入口 =====

// 测试用例 1
const nums1 = [2, 7, 11, 15];
const target1 = 9;
console.log("Test 1:", JSON.stringify(twoSum(nums1, target1)));
// 期望输出: [0, 1]

// 测试用例 2
const nums2 = [3, 2, 4];
const target2 = 6;
console.log("Test 2:", JSON.stringify(twoSum(nums2, target2)));
// 期望输出: [1, 2]

// 测试用例 3
const nums3 = [3, 3];
const target3 = 6;
console.log("Test 3:", JSON.stringify(twoSum(nums3, target3)));
// 期望输出: [0, 1]