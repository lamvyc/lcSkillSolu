/**
 * 合并两个有序数组
 *
 * 给你两个按非递减顺序排列的整数数组 nums1 和 nums2，另有两个整数 m 和 n ，
 * 分别表示 nums1 和 nums2 中的元素数目。请你合并 nums2 到 nums1 中，
 * 使合并后的数组同样按非递减顺序排列。
 * 注意：最终，合并后数组不应由函数返回，而是存储在数组 nums1 中。
 * 为了应对这种情况，nums1 的初始长度为 m + n，其中前 m 个元素表示应合并的元素，
 * 后 n 个元素为 0 ，应忽略。nums2 的长度为 n 。
 *
 * 示例 1：
 *   输入：nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
 *   输出：[1,2,2,3,5,6]
 *   解释：需要合并 [1,2,3] 和 [2,5,6] 。合并结果是 [1,2,2,3,5,6] 。
 *
 * 示例 2：
 *   输入：nums1 = [1], m = 1, nums2 = [], n = 0
 *   输出：[1]
 *   解释：需要合并 [1] 和 [] 。合并结果是 [1] 。
 *
 * 示例 3：
 *   输入：nums1 = [0], m = 0, nums2 = [1], n = 1
 *   输出：[1]
 *   解释：需要合并的数组是 [] 和 [1] 。合并结果是 [1] 。
 *        因为 nums1 中仅包含 0 ，所以合并结果存放在 nums1[0] 处。
 *
 * @param {number[]} nums1 目标数组，长度为 m + n，前 m 个为有效元素，后 n 个为 0 占位（原地修改）
 * @param {number} m nums1 中的有效元素数目
 * @param {number[]} nums2 待合并数组
 * @param {number} n nums2 中的元素数目
 * @returns {void} 不返回任何东西，而是原地修改 nums1
 */
var merge = function(nums1, m, nums2, n) {
    // 三指针初始化：p1 指向 nums1 有效区末尾，p2 指向 nums2 末尾，p 指向 nums1 物理末尾
    let p1 = m - 1;
    let p2 = n - 1;
    let p = m + n - 1;

    // 从后往前比较两个数组末尾的元素，较大者放入 nums1[p]
    while (p1 >= 0 && p2 >= 0) {
        // nums1[p1] 更大：直接放到末尾，p1 与 p 同时前移
        if (nums1[p1] > nums2[p2]) {
            nums1[p] = nums1[p1];
            p1--;
        } else {
            // nums2[p2] 更大或相等：放入 nums2[p2]，p2 与 p 同时前移
            nums1[p] = nums2[p2];
            p2--;
        }
        p--;
    }

    // 若 nums2 还有剩余元素（nums1 已取完），依次拷贝到 nums1 前部
    // 若 nums1 有剩余则无需处理，它们本就在正确位置上
    while (p2 >= 0) {
        nums1[p] = nums2[p2];
        p--;
        p2--;
    }

    /*
    备选思路（从前往后合并 + 临时数组）：
    先复制一份 nums1 前 m 个元素到临时数组 temp，然后用归并双指针
    从头扫描 temp 与 nums2，把较小者依次写回 nums1。需要 O(m) 额外空间，
    不符合"尽可能用 O(1) 空间"的优化要求，仅作对比参考。
    const temp = nums1.slice(0, m);
    let i = 0, j = 0, k = 0;
    while (i < m && j < n) {
        nums1[k++] = temp[i] <= nums2[j] ? temp[i++] : nums2[j++];
    }
    while (i < m) nums1[k++] = temp[i++];
    while (j < n) nums1[k++] = nums2[j++];
    */
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 88. 合并两个有序数组 测试 ===\n');

    // 测试用例 1
    const nums1_1 = [1, 2, 3, 0, 0, 0];
    const m1 = 3;
    const nums2_1 = [2, 5, 6];
    const n1 = 3;
    console.log('Test 1 输入: nums1 =', nums1_1, ', m =', m1, ', nums2 =', nums2_1, ', n =', n1);
    merge(nums1_1, m1, nums2_1, n1);
    console.log('Test 1 输出:', nums1_1);
    // 期望输出: [ 1, 2, 2, 3, 5, 6 ]

    // 测试用例 2（边界情况：nums2 为空）
    const nums1_2 = [1];
    const m2 = 1;
    const nums2_2 = [];
    const n2 = 0;
    console.log('Test 2 输入: nums1 =', nums1_2, ', m =', m2, ', nums2 =', nums2_2, ', n =', n2);
    merge(nums1_2, m2, nums2_2, n2);
    console.log('Test 2 输出:', nums1_2);
    // 期望输出: [ 1 ]

    // 测试用例 3（边界情况：nums1 有效区为空）
    const nums1_3 = [0];
    const m3 = 0;
    const nums2_3 = [1];
    const n3 = 1;
    console.log('Test 3 输入: nums1 =', nums1_3, ', m =', m3, ', nums2 =', nums2_3, ', n =', n3);
    merge(nums1_3, m3, nums2_3, n3);
    console.log('Test 3 输出:', nums1_3);
    // 期望输出: [ 1 ]

    // 测试用例 4（nums1 元素全部小于 nums2）
    const nums1_4 = [1, 2, 3, 0, 0, 0];
    const m4 = 3;
    const nums2_4 = [4, 5, 6];
    const n4 = 3;
    console.log('Test 4 输入: nums1 =', nums1_4, ', m =', m4, ', nums2 =', nums2_4, ', n =', n4);
    merge(nums1_4, m4, nums2_4, n4);
    console.log('Test 4 输出:', nums1_4);
    // 期望输出: [ 1, 2, 3, 4, 5, 6 ]

    // 测试用例 5（nums1 元素全部大于 nums2）
    const nums1_5 = [4, 5, 6, 0, 0, 0];
    const m5 = 3;
    const nums2_5 = [1, 2, 3];
    const n5 = 3;
    console.log('Test 5 输入: nums1 =', nums1_5, ', m =', m5, ', nums2 =', nums2_5, ', n =', n5);
    merge(nums1_5, m5, nums2_5, n5);
    console.log('Test 5 输出:', nums1_5);
    // 期望输出: [ 1, 2, 3, 4, 5, 6 ]

    // 测试用例 6（含相等元素）
    const nums1_6 = [1, 2, 2, 0, 0, 0];
    const m6 = 3;
    const nums2_6 = [2, 3, 4];
    const n6 = 3;
    console.log('Test 6 输入: nums1 =', nums1_6, ', m =', m6, ', nums2 =', nums2_6, ', n =', n6);
    merge(nums1_6, m6, nums2_6, n6);
    console.log('Test 6 输出:', nums1_6);
    // 期望输出: [ 1, 2, 2, 2, 3, 4 ]
})();
