/**
 * 两个数组的交集
 *
 * 给定两个数组 nums1 和 nums2，返回它们的交集。输出结果中的每个元素一定是唯一的。
 * 可以不考虑输出结果的顺序。
 *
 * 示例 1：
 *   输入：nums1 = [1,2,2,1], nums2 = [2,2]
 *   输出：[2]
 *
 * 示例 2：
 *   输入：nums1 = [4,9,5], nums2 = [9,4,9,8,4]
 *   输出：[9,4]（[4,9] 也正确）
 *
 * @param {number[]} nums1 第一个数组
 * @param {number[]} nums2 第二个数组
 * @returns {number[]} 交集数组（元素唯一，顺序不限）
 */
var intersection = function(nums1, nums2) {
    // 用 set1 记录 nums1 中出现过的元素
    const set1 = new Set(nums1);

    // resultSet 收集交集元素，天然去重
    const resultSet = new Set();
    for (const num of nums2) {
        // 当前元素在 nums1 中出现过，则加入结果集
        if (set1.has(num)) {
            resultSet.add(num);
        }
    }

    // 把结果集转换成数组返回
    return [...resultSet];
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 349. 两个数组的交集 测试 ===\n');

    // 测试用例 1
    const nums1 = [1, 2, 2, 1];
    const nums2 = [2, 2];
    console.log('Test 1 输入: nums1 =', nums1, ', nums2 =', nums2);
    console.log('Test 1 输出:', intersection(nums1, nums2));
    // 期望输出: [2]

    // 测试用例 2
    const nums3 = [4, 9, 5];
    const nums4 = [9, 4, 9, 8, 4];
    console.log('Test 2 输入: nums1 =', nums3, ', nums2 =', nums4);
    console.log('Test 2 输出:', intersection(nums3, nums4));
    // 期望输出: [9, 4]（顺序不限）

    // 测试用例 3（边界情况：无交集）
    const nums5 = [1, 2, 3];
    const nums6 = [4, 5, 6];
    console.log('Test 3 输入: nums1 =', nums5, ', nums2 =', nums6);
    console.log('Test 3 输出:', intersection(nums5, nums6));
    // 期望输出: []

    // 测试用例 4（边界情况：两个空数组）
    const nums7 = [];
    const nums8 = [];
    console.log('Test 4 输入: nums1 =', nums7, ', nums2 =', nums8);
    console.log('Test 4 输出:', intersection(nums7, nums8));
    // 期望输出: []
})();
