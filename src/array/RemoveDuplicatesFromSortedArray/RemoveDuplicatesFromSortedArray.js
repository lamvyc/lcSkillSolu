/**
 * 删除有序数组中的重复项
 *
 * 给你一个非严格递增排列的数组 nums ，请你原地删除重复出现的元素，
 * 使每个元素只出现一次 ，返回删除后数组的新长度 k 。元素的相对顺序应保持一致。
 * 不要使用额外的数组空间，你必须在原地修改输入数组并在使用 O(1) 额外空间的条件下完成。
 *
 * 示例 1：
 *   输入：nums = [1,1,2]
 *   输出：2，nums = [1,2,_]
 *   解释：函数应该返回新的长度 2 ，并且原数组 nums 的前两个元素被修改为 1, 2 。
 *        不需要考虑数组中超出新长度后面的元素。
 *
 * 示例 2：
 *   输入：nums = [0,0,1,1,1,2,2,3,3,4]
 *   输出：5，nums = [0,1,2,3,4]
 *   解释：函数应该返回新的长度 5 ，并且原数组 nums 的前五个元素被修改为 0, 1, 2, 3, 4 。
 *        不需要考虑数组中超出新长度后面的元素。
 *
 * @param {number[]} nums 非严格递增排列的整数数组（原地修改）
 * @returns {number} 删除重复项后数组的新长度 k
 */
var removeDuplicates = function(nums) {
    // 空数组直接返回 0，无需处理
    if (nums.length === 0) {
        return 0;
    }

    // 慢指针 slow 初始指向第 0 个元素，它始终指向"最后一个不重复元素"所在的位置
    let slow = 0;

    // 快指针 fast 从第 1 个元素开始向后遍历
    for (let fast = 1; fast < nums.length; fast++) {
        // 遇到与 nums[slow] 不同的元素，说明出现了一个新的不重复元素
        if (nums[fast] !== nums[slow]) {
            // slow 前移一位，指向下一个要放置的位置
            slow++;
            // 把新元素复制到 slow 指向的位置，完成"去重"
            nums[slow] = nums[fast];
        }
        // 若相等则跳过，fast 继续向后扫描
    }

    // slow 是最后一个不重复元素的下标，新长度为 slow + 1
    return slow + 1;

    /*
    备选思路（覆盖 + 补位法）：
    先用同样的快慢指针逻辑把不重复元素依次写到数组前部，
    再根据返回的新长度把数组末尾多余部分置为 null，两阶段完成"物理删除"。
    let slow = 0;
    for (let fast = 0; fast < nums.length; fast++) {
        if (nums[fast] !== nums[slow]) {
            slow++;
            nums[slow] = nums[fast];
        }
    }
    const k = slow + 1;
    for (let i = k; i < nums.length; i++) {
        nums[i] = null;
    }
    return k;
    */
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 26. 删除有序数组中的重复项 测试 ===\n');

    // 测试用例 1
    const nums1 = [1, 1, 2];
    console.log('Test 1 输入:', nums1);
    const k1 = removeDuplicates(nums1);
    console.log('Test 1 输出: k =', k1, ', 前 k 个元素 =', nums1.slice(0, k1));
    // 期望输出: k = 2, 前 k 个元素 = [ 1, 2 ]

    // 测试用例 2
    const nums2 = [0, 0, 1, 1, 1, 2, 2, 3, 3, 4];
    console.log('Test 2 输入:', nums2);
    const k2 = removeDuplicates(nums2);
    console.log('Test 2 输出: k =', k2, ', 前 k 个元素 =', nums2.slice(0, k2));
    // 期望输出: k = 5, 前 k 个元素 = [ 0, 1, 2, 3, 4 ]

    // 测试用例 3（边界情况：单元素数组）
    const nums3 = [1];
    console.log('Test 3 输入:', nums3);
    const k3 = removeDuplicates(nums3);
    console.log('Test 3 输出: k =', k3, ', 前 k 个元素 =', nums3.slice(0, k3));
    // 期望输出: k = 1, 前 k 个元素 = [ 1 ]

    // 测试用例 4（边界情况：空数组）
    const nums4 = [];
    console.log('Test 4 输入:', nums4);
    const k4 = removeDuplicates(nums4);
    console.log('Test 4 输出: k =', k4);
    // 期望输出: k = 0

    // 测试用例 5（全部相同元素）
    const nums5 = [7, 7, 7, 7];
    console.log('Test 5 输入:', nums5);
    const k5 = removeDuplicates(nums5);
    console.log('Test 5 输出: k =', k5, ', 前 k 个元素 =', nums5.slice(0, k5));
    // 期望输出: k = 1, 前 k 个元素 = [ 7 ]

    // 测试用例 6（无重复元素）
    const nums6 = [1, 2, 3, 4];
    console.log('Test 6 输入:', nums6);
    const k6 = removeDuplicates(nums6);
    console.log('Test 6 输出: k =', k6, ', 前 k 个元素 =', nums6.slice(0, k6));
    // 期望输出: k = 4, 前 k 个元素 = [ 1, 2, 3, 4 ]
})();
