/**
 * 数组中的第K个最大元素
 *
 * 给定整数数组 nums 和整数 k，请返回数组中第 k 个最大的元素。
 * 请注意，你需要找的是数组排序后的第 k 个最大的元素，而不是第 k 个不同的元素。
 *
 * @example
 * 输入：nums = [3,2,1,5,6,4], k = 2
 * 输出：5
 *
 * @example
 * 输入：nums = [3,2,3,1,2,4,5,5,6], k = 4
 * 输出：4
 *
 * @param {number[]} nums - 整数数组
 * @param {number} k - 第 k 大（1 <= k <= nums.length）
 * @return {number} 数组中第 k 个最大的元素
 */

/**
 * 最小堆（MinHeap）：基于数组的二叉堆
 * 堆的性质：父节点 <= 子节点，所以堆顶（下标 0）永远是堆中最小的元素。
 * 为什么用最小堆找第 K 大？
 * 因为我们要维护"最大的 k 个元素"这个集合，只需要知道这个集合的边界
 * （最小值，即堆顶）。新元素只有比堆顶大才可能进入前 k 大，
 * 此时弹出堆顶再入堆，堆内始终是最大的 k 个元素，遍历结束后堆顶就是第 k 大。
 * 相比排序 O(n log n)，用大小为 k 的堆只需 O(n log k)，空间只需 O(k)。
 */
class MinHeap {
    constructor() {
        this.data = []; // 用数组存储堆元素，下标 i 的左右孩子是 2*i+1 和 2*i+2
    }

    size() {
        return this.data.length;
    }

    peek() {
        return this.data[0]; // 堆顶（最小值）
    }

    push(val) {
        this.data.push(val);                 // 先放到数组末尾（堆的最后）
        this.siftUp(this.data.length - 1);   // 再向上调整，恢复堆序
    }

    pop() {
        if (this.data.length === 0) return null;
        const top = this.data[0];
        const last = this.data.pop();        // 取出最后一个元素
        if (this.data.length > 0) {
            this.data[0] = last;             // 把最后一个元素放到堆顶
            this.siftDown(0);                // 再向下调整，恢复堆序
        }
        return top;
    }

    // 向上调整：新插入的元素可能比父节点小，需要不断和父节点交换
    siftUp(i) {
        while (i > 0) {
            const parent = Math.floor((i - 1) / 2); // 父节点下标
            if (this.data[parent] <= this.data[i]) break; // 已满足堆序
            [this.data[parent], this.data[i]] = [this.data[i], this.data[parent]]; // 交换
            i = parent;
        }
    }

    // 向下调整：被换到堆顶的元素可能比孩子大，需要和更小的孩子交换
    siftDown(i) {
        const n = this.data.length;
        while (true) {
            let smallest = i;
            const left = 2 * i + 1;
            const right = 2 * i + 2;
            if (left < n && this.data[left] < this.data[smallest]) smallest = left;
            if (right < n && this.data[right] < this.data[smallest]) smallest = right;
            if (smallest === i) break; // 已是三者中最小的，堆序恢复
            [this.data[i], this.data[smallest]] = [this.data[smallest], this.data[i]];
            i = smallest;
        }
    }
}

var findKthLargest = function(nums, k) {
    // 小顶堆：堆顶是堆中最小的元素
    const minHeap = new MinHeap();

    for (const num of nums) {
        // 堆未满（少于 k 个）时直接入堆
        if (minHeap.size() < k) {
            minHeap.push(num);
        } else if (num > minHeap.peek()) {
            // 堆已满：只有比堆顶（当前第 k 大的候选）更大的元素才有资格进入
            minHeap.pop();
            minHeap.push(num);
        }
        // 若 num <= 堆顶，说明它连"最大的 k 个"中最小的都算不上，直接忽略
    }

    // 堆顶就是最大的 k 个元素中最小的那个 = 第 k 大的元素
    return minHeap.peek();
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 215. 数组中的第K个最大元素 测试 ===\n');

    // 测试用例 1：题目示例
    const nums1 = [3, 2, 1, 5, 6, 4];
    const k1 = 2;
    console.log('Test 1 输入:', nums1, ', k =', k1);
    console.log('Test 1 输出:', findKthLargest(nums1, k1));
    // 期望输出: 5

    // 测试用例 2：题目示例（含重复元素）
    const nums2 = [3, 2, 3, 1, 2, 4, 5, 5, 6];
    const k2 = 4;
    console.log('Test 2 输入:', nums2, ', k =', k2);
    console.log('Test 2 输出:', findKthLargest(nums2, k2));
    // 期望输出: 4

    // 测试用例 3（边界情况：k = 1，第 1 大即最大值）
    const nums3 = [7, 3, 9, 1];
    const k3 = 1;
    console.log('Test 3 输入:', nums3, ', k =', k3);
    console.log('Test 3 输出:', findKthLargest(nums3, k3));
    // 期望输出: 9

    // 测试用例 4（边界情况：k = n，第 n 大即最小值）
    const nums4 = [7, 3, 9, 1];
    const k4 = 4;
    console.log('Test 4 输入:', nums4, ', k =', k4);
    console.log('Test 4 输出:', findKthLargest(nums4, k4));
    // 期望输出: 1

    // 测试用例 5（边界情况：单元素数组）
    const nums5 = [5];
    const k5 = 1;
    console.log('Test 5 输入:', nums5, ', k =', k5);
    console.log('Test 5 输出:', findKthLargest(nums5, k5));
    // 期望输出: 5
})();


/**
 * // 备选思路 1：快速选择（QuickSelect，平均 O(n)）
 * // 类似快速排序的 partition，根据基准下标与 n-k 的关系只递归一侧，
 * // 平均 O(n)，但最坏 O(n^2)，且会修改原数组。
 * //
 * // 备选思路 2：排序后取值（O(n log n)）
 * // nums.sort((a, b) => a - b) 后取 nums[nums.length - k]。
 * // 实现最简单，但 O(n log n) 比堆的 O(n log k) 慢。
 * */
