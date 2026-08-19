/**
 * 前 K 个高频元素
 *
 * 给你一个整数数组 nums 和一个整数 k，请你返回其中出现频率前 k 高的元素。
 * 你可以按任意顺序返回答案。
 * 要求算法时间复杂度必须优于 O(n log n)。
 *
 * @example
 * 输入：nums = [1,1,1,2,2,3], k = 2
 * 输出：[1,2]
 *
 * @example
 * 输入：nums = [1], k = 1
 * 输出：[1]
 *
 * @param {number[]} nums - 整数数组
 * @param {number} k - 需要返回的高频元素个数
 * @return {number[]} 出现频率前 k 高的元素（顺序任意）
 */

/**
 * 最小堆（MinHeap）：基于数组的二叉堆
 * 堆的性质：父节点 <= 子节点（按比较器 compare 判断），堆顶永远是堆中最小的元素。
 * 为什么用最小堆找前 K 高频？
 * 因为我们要维护"频率最高的 k 个元素"这个集合，只需要知道这个集合的边界
 * （频率最低的那个，即堆顶）。新元素只有频率比堆顶高才可能进入前 k，
 * 此时弹出堆顶再入堆，堆内始终是频率最高的 k 个元素。
 * 整体复杂度 O(n log k)，优于题目要求的 O(n log n)。
 */
class MinHeap {
    constructor(compare) {
        this.data = [];                        // 用数组存储堆元素
        this.compare = compare || ((a, b) => a - b); // 比较器，默认按数值升序
    }

    size() {
        return this.data.length;
    }

    peek() {
        return this.data[0]; // 堆顶（按比较器最小的元素）
    }

    push(val) {
        this.data.push(val);                  // 先放到数组末尾（堆的最后）
        this.siftUp(this.data.length - 1);    // 再向上调整，恢复堆序
    }

    pop() {
        if (this.data.length === 0) return null;
        const top = this.data[0];
        const last = this.data.pop();         // 取出最后一个元素
        if (this.data.length > 0) {
            this.data[0] = last;              // 把最后一个元素放到堆顶
            this.siftDown(0);                 // 再向下调整，恢复堆序
        }
        return top;
    }

    // 向上调整：新插入的元素可能比父节点"小"，需要不断和父节点交换
    siftUp(i) {
        while (i > 0) {
            const parent = Math.floor((i - 1) / 2); // 父节点下标
            if (this.compare(this.data[parent], this.data[i]) <= 0) break; // 已满足堆序
            [this.data[parent], this.data[i]] = [this.data[i], this.data[parent]]; // 交换
            i = parent;
        }
    }

    // 向下调整：被换到堆顶的元素可能比孩子"大"，需要和更小的孩子交换
    siftDown(i) {
        const n = this.data.length;
        while (true) {
            let smallest = i;
            const left = 2 * i + 1;
            const right = 2 * i + 2;
            if (left < n && this.compare(this.data[left], this.data[smallest]) < 0) smallest = left;
            if (right < n && this.compare(this.data[right], this.data[smallest]) < 0) smallest = right;
            if (smallest === i) break; // 已是三者中最小的，堆序恢复
            [this.data[i], this.data[smallest]] = [this.data[smallest], this.data[i]];
            i = smallest;
        }
    }
}

var topKFrequent = function(nums, k) {
    // 第一步：统计每个数字出现的频率
    const freqMap = new Map();
    for (const num of nums) {
        freqMap.set(num, (freqMap.get(num) || 0) + 1);
    }

    // 第二步：小顶堆，堆元素为 { num, freq }，按 freq 升序比较（堆顶频率最小）
    const minHeap = new MinHeap((a, b) => a.freq - b.freq);

    for (const [num, freq] of freqMap) {
        // 堆未满（少于 k 个）时直接入堆
        if (minHeap.size() < k) {
            minHeap.push({ num, freq });
        } else if (freq > minHeap.peek().freq) {
            // 堆已满：只有频率比堆顶（前 k 高频中最低的）更高的才替换
            minHeap.pop();
            minHeap.push({ num, freq });
        }
        // 若 freq <= 堆顶频率，说明它进不了前 k 高频，直接忽略
    }

    // 第三步：把堆里的数字取出来，顺序任意
    const result = [];
    while (minHeap.size() > 0) {
        result.push(minHeap.pop().num);
    }
    return result;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 347. 前 K 个高频元素 测试 ===\n');

    // 测试用例 1：题目示例
    const nums1 = [1, 1, 1, 2, 2, 3];
    const k1 = 2;
    console.log('Test 1 输入:', nums1, ', k =', k1);
    console.log('Test 1 输出:', topKFrequent(nums1, k1));
    // 期望输出: [1, 2]（顺序任意）

    // 测试用例 2：题目示例（单元素）
    const nums2 = [1];
    const k2 = 1;
    console.log('Test 2 输入:', nums2, ', k =', k2);
    console.log('Test 2 输出:', topKFrequent(nums2, k2));
    // 期望输出: [1]

    // 测试用例 3（边界情况：k = nums 长度，所有元素各不相同，返回全部元素）
    const nums3 = [4, 1, -1, 2, 3];
    const k3 = 5;
    console.log('Test 3 输入:', nums3, ', k =', k3);
    console.log('Test 3 输出:', topKFrequent(nums3, k3));
    // 期望输出: [4, 1, -1, 2, 3]（顺序任意）

    // 测试用例 4（边界情况：所有元素相同）
    const nums4 = [5, 5, 5, 5];
    const k4 = 1;
    console.log('Test 4 输入:', nums4, ', k =', k4);
    console.log('Test 4 输出:', topKFrequent(nums4, k4));
    // 期望输出: [5]

    // 测试用例 5（补充：负数 + 明显的高频元素）
    const nums5 = [3, 0, 1, 0];
    const k5 = 1;
    console.log('Test 5 输入:', nums5, ', k =', k5);
    console.log('Test 5 输出:', topKFrequent(nums5, k5));
    // 期望输出: [0]
})();


/**
 * // 备选思路 1：桶排序（O(n)）
 * // 频率最多为 n，开一个长度为 n+1 的桶数组，下标 i 存"出现 i 次的数字"，
 * // 从高到低遍历桶收集前 k 个。时间复杂度 O(n)，但需要额外 O(n) 空间。
 * //
 * // 备选思路 2：全量排序（O(n log n)）
 * // 统计频率后按频率降序排序取前 k 个，但 O(n log n) 不满足题目要求。
 * */
