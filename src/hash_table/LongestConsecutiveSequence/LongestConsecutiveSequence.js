/**
 * 最长连续序列
 *
 * 给定一个未排序的整数数组 nums，找出数字连续的最长序列（不要求序列元素在原数组中连续）的长度。
 * 请你设计并实现时间复杂度为 O(n) 的算法解决此问题。
 *
 * 示例 1：
 *   输入：nums = [100,4,200,1,3,2]
 *   输出：4
 *   解释：最长数字连续序列是 [1, 2, 3, 4]，它的长度为 4。
 *
 * 示例 2：
 *   输入：nums = [0,3,7,2,5,8,4,6,0,1]
 *   输出：9
 *
 * @param {number[]} nums 未排序的整数数组
 * @returns {number} 最长连续序列的长度
 */
var longestConsecutive = function(nums) {
    // 把元素放入 Set，去重并支持 O(1) 的包含判断
    const set = new Set(nums);

    // 记录最长连续序列的长度
    let longest = 0;

    // 遍历每个元素
    for (const num of set) {
        // 只有当 num - 1 不在集合中时，num 才是某个连续序列的起点，
        // 这样每个序列只会从起点统计一次，保证 O(n)
        if (!set.has(num - 1)) {
            let currentNum = num;
            let currentLen = 1;

            // 从起点向后连续计数
            while (set.has(currentNum + 1)) {
                currentNum++;
                currentLen++;
            }

            // 更新最长长度
            longest = Math.max(longest, currentLen);
        }
    }

    return longest;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 128. 最长连续序列 测试 ===\n');

    // 测试用例 1
    const nums1 = [100, 4, 200, 1, 3, 2];
    console.log('Test 1 输入:', nums1);
    console.log('Test 1 输出:', longestConsecutive(nums1));
    // 期望输出: 4

    // 测试用例 2
    const nums2 = [0, 3, 7, 2, 5, 8, 4, 6, 0, 1];
    console.log('Test 2 输入:', nums2);
    console.log('Test 2 输出:', longestConsecutive(nums2));
    // 期望输出: 9

    // 测试用例 3（边界情况：空数组）
    const nums3 = [];
    console.log('Test 3 输入:', nums3);
    console.log('Test 3 输出:', longestConsecutive(nums3));
    // 期望输出: 0

    // 测试用例 4（边界情况：单元素数组）
    const nums4 = [1];
    console.log('Test 4 输入:', nums4);
    console.log('Test 4 输出:', longestConsecutive(nums4));
    // 期望输出: 1

    // 测试用例 5（边界情况：重复元素）
    const nums5 = [1, 1, 1];
    console.log('Test 5 输入:', nums5);
    console.log('Test 5 输出:', longestConsecutive(nums5));
    // 期望输出: 1
})();
