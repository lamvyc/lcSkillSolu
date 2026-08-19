/**
 * 移动零
 *
 * 给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。
 * 请注意，必须在不复制数组的情况下原地对数组进行操作。
 *
 * 示例 1：
 *   输入：nums = [0,1,0,3,12]
 *   输出：[1,3,12,0,0]
 *
 * 示例 2：
 *   输入：nums = [0]
 *   输出：[0]
 *
 * @param {number[]} nums 需要原地修改的整数数组
 * @returns {void} 不返回任何东西，而是原地修改数组
 */
var moveZeroes = function(nums) {
    // 慢指针 slow 指向下一个非零元素应放置的位置，初始为 0
    let slow = 0;

    // 快指针 fast 从头遍历整个数组
    for (let fast = 0; fast < nums.length; fast++) {
        // 遇到非零元素：把它交换到 slow 指向的位置，然后 slow 前移
        if (nums[fast] !== 0) {
            // 交换 nums[slow] 与 nums[fast]，保证非零元素依次就位
            [nums[slow], nums[fast]] = [nums[fast], nums[slow]];
            slow++;
        }
        // 遇到 0 则跳过，fast 继续向后扫描
    }
    // 遍历结束后，[0, slow) 是非零元素，[slow, 末尾) 全部为 0

    /*
    备选思路（先覆盖后补零）：
    与交换法不同，这里快指针把非零元素直接覆盖到前部，最后再把
    数组尾部剩余位置统一补 0。少一次交换开销，同样满足原地要求。
    let slow = 0;
    for (let fast = 0; fast < nums.length; fast++) {
        if (nums[fast] !== 0) {
            nums[slow++] = nums[fast];
        }
    }
    while (slow < nums.length) {
        nums[slow++] = 0;
    }
    */
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 283. 移动零 测试 ===\n');

    // 测试用例 1
    const nums1 = [0, 1, 0, 3, 12];
    console.log('Test 1 输入:', nums1);
    moveZeroes(nums1);
    console.log('Test 1 输出:', nums1);
    // 期望输出: [ 1, 3, 12, 0, 0 ]

    // 测试用例 2（边界情况：单元素数组且为 0）
    const nums2 = [0];
    console.log('Test 2 输入:', nums2);
    moveZeroes(nums2);
    console.log('Test 2 输出:', nums2);
    // 期望输出: [ 0 ]

    // 测试用例 3（边界情况：无 0）
    const nums3 = [1, 2, 3];
    console.log('Test 3 输入:', nums3);
    moveZeroes(nums3);
    console.log('Test 3 输出:', nums3);
    // 期望输出: [ 1, 2, 3 ]

    // 测试用例 4（边界情况：全部为 0）
    const nums4 = [0, 0, 0];
    console.log('Test 4 输入:', nums4);
    moveZeroes(nums4);
    console.log('Test 4 输出:', nums4);
    // 期望输出: [ 0, 0, 0 ]

    // 测试用例 5（边界情况：空数组）
    const nums5 = [];
    console.log('Test 5 输入:', nums5);
    moveZeroes(nums5);
    console.log('Test 5 输出:', nums5);
    // 期望输出: []

    // 测试用例 6（零散分布在首尾之间）
    const nums6 = [0, 0, 1];
    console.log('Test 6 输入:', nums6);
    moveZeroes(nums6);
    console.log('Test 6 输出:', nums6);
    // 期望输出: [ 1, 0, 0 ]
})();
