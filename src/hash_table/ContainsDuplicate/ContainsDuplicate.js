/**
 * 存在重复元素
 *
 * 给你一个整数数组 nums。如果任一值在数组中出现至少两次，返回 true；
 * 如果数组中每个元素互不相同，返回 false。
 *
 * 示例 1：
 *   输入：nums = [1,2,3,1]
 *   输出：true
 *
 * 示例 2：
 *   输入：nums = [1,2,3,4]
 *   输出：false
 *
 * 示例 3：
 *   输入：nums = [1,1,1,3,3,4,3,2,4,2]
 *   输出：true
 *
 * @param {number[]} nums 整数数组
 * @returns {boolean} 存在重复元素返回 true，否则返回 false
 */
var containsDuplicate = function(nums) {
    // Set 记录已经出现过的元素
    const set = new Set();

    // 边遍历边 add，add 返回 false 说明该元素已存在，即出现重复
    for (const num of nums) {
        if (set.has(num)) {
            return true;
        }
        set.add(num);
    }

    // 所有元素都互不相同
    return false;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 217. 存在重复元素 测试 ===\n');

    // 测试用例 1
    const nums1 = [1, 2, 3, 1];
    console.log('Test 1 输入:', nums1);
    console.log('Test 1 输出:', containsDuplicate(nums1));
    // 期望输出: true

    // 测试用例 2
    const nums2 = [1, 2, 3, 4];
    console.log('Test 2 输入:', nums2);
    console.log('Test 2 输出:', containsDuplicate(nums2));
    // 期望输出: false

    // 测试用例 3
    const nums3 = [1, 1, 1, 3, 3, 4, 3, 2, 4, 2];
    console.log('Test 3 输入:', nums3);
    console.log('Test 3 输出:', containsDuplicate(nums3));
    // 期望输出: true

    // 测试用例 4（边界情况：空数组）
    const nums4 = [];
    console.log('Test 4 输入:', nums4);
    console.log('Test 4 输出:', containsDuplicate(nums4));
    // 期望输出: false

    // 测试用例 5（边界情况：单元素数组）
    const nums5 = [5];
    console.log('Test 5 输入:', nums5);
    console.log('Test 5 输出:', containsDuplicate(nums5));
    // 期望输出: false
})();
