/**
 * 两个数组的交集 II
 *
 * 给你两个整数数组 nums1 和 nums2，以数组形式返回两数组的交集。
 * 返回结果中每个元素出现的次数，应与元素在两个数组中都出现的次数一致（取较小值）。
 * 可以不考虑输出结果的顺序。
 *
 * 示例 1：
 *   输入：nums1 = [1,2,2,1], nums2 = [2,2]
 *   输出：[2,2]
 *
 * 示例 2：
 *   输入：nums1 = [4,9,5], nums2 = [9,4,9,8,4]
 *   输出：[4,9]
 *
 * @param {number[]} nums1 第一个数组
 * @param {number[]} nums2 第二个数组
 * @returns {number[]} 交集数组（每个元素出现次数取两个数组中的较小值，顺序不限）
 */
var intersect = function(nums1, nums2) {
    // 统计 nums1 中每个元素的出现次数
    const countMap = new Map();
    for (const num of nums1) {
        countMap.set(num, (countMap.get(num) || 0) + 1);
    }

    // 遍历 nums2，命中且还有剩余次数就加入结果
    const result = [];
    for (const num of nums2) {
        const count = countMap.get(num) || 0;
        if (count > 0) {
            result.push(num);
            // 该元素已被消耗一次，次数减 1
            countMap.set(num, count - 1);
        }
    }

    return result;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 350. 两个数组的交集 II 测试 ===\n');

    // 测试用例 1
    const nums1 = [1, 2, 2, 1];
    const nums2 = [2, 2];
    console.log('Test 1 输入: nums1 =', nums1, ', nums2 =', nums2);
    console.log('Test 1 输出:', intersect(nums1, nums2));
    // 期望输出: [2, 2]

    // 测试用例 2
    const nums3 = [4, 9, 5];
    const nums4 = [9, 4, 9, 8, 4];
    console.log('Test 2 输入: nums1 =', nums3, ', nums2 =', nums4);
    console.log('Test 2 输出:', intersect(nums3, nums4));
    // 期望输出: [4, 9]

    // 测试用例 3（边界情况：无交集）
    const nums5 = [1, 2, 3];
    const nums6 = [4, 5, 6];
    console.log('Test 3 输入: nums1 =', nums5, ', nums2 =', nums6);
    console.log('Test 3 输出:', intersect(nums5, nums6));
    // 期望输出: []

    // 测试用例 4（边界情况：包含重复元素，取较小次数）
    const nums7 = [1, 1, 1];
    const nums8 = [1, 1];
    console.log('Test 4 输入: nums1 =', nums7, ', nums2 =', nums8);
    console.log('Test 4 输出:', intersect(nums7, nums8));
    // 期望输出: [1, 1]
})();
