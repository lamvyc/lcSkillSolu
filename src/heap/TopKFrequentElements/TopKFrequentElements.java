package heap.TopKFrequentElements;

import java.util.*;

/**
 * 前 K 个高频元素
 * <p>
 * 给你一个整数数组 nums 和一个整数 k，请你返回其中出现频率前 k 高的元素。
 * 你可以按任意顺序返回答案。
 * 要求算法时间复杂度必须优于 O(n log n)。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入: nums = [1,1,1,2,2,3], k = 2
 * 输出: [1,2]
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入: nums = [1], k = 1
 * 输出: [1]
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/top-k-frequent-elements/">LeetCode 347. 前 K 个高频元素</a>
 */
public class TopKFrequentElements {

    /**
     * 返回数组中出现频率前 k 高的元素。
     * <p>
     * 第一步用 HashMap 统计每个数字出现的次数；
     * 第二步维护一个大小为 k 的小顶堆，堆元素是 int[]（[数字, 频率]），
     * 按频率升序比较（频率最小的在堆顶）。遍历 map 的每个 entry：
     * 堆未满直接加入；堆满且新 entry 的频率大于堆顶频率时，弹出堆顶再入堆。
     * 结束时堆里就是频率最高的 k 个元素，把它们取出来返回即可（顺序任意）。
     * 为什么用小顶堆而不是大顶堆？小顶堆的堆顶是"当前前 k 高频中最弱的一个"，
     * 新元素只需和它比较即可决定去留，整体复杂度 O(n log k)，优于 O(n log n)。
     * </p>
     *
     * @param nums 整数数组
     * @param k    需要返回的高频元素个数
     * @return 出现频率前 k 高的元素数组（顺序任意）
     */
    public int[] topKFrequent(int[] nums, int k) {
        // 第一步：统计每个数字出现的频率
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // 第二步：小顶堆，堆元素为 [数字, 频率]，按频率升序比较（堆顶频率最小）
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[1] - b[1]);

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();
            // 堆未满（少于 k 个）时直接入堆
            if (minHeap.size() < k) {
                minHeap.offer(new int[]{num, freq});
            } else if (freq > minHeap.peek()[1]) {
                // 堆已满：只有频率比堆顶（前 k 高频中最低的）更高的才替换
                minHeap.poll();
                minHeap.offer(new int[]{num, freq});
            }
            // 若 freq <= 堆顶频率，说明它进不了前 k 高频，直接忽略
        }

        // 第三步：把堆里的数字取出来，顺序任意
        int[] result = new int[k];
        int i = 0;
        for (int[] item : minHeap) {
            result[i++] = item[0];
        }
        return result;
    }

    /*
     * 备选思路 1：桶排序（O(n)）
     * 频率最多为 n，可以开一个长度为 n+1 的桶数组，下标 i 存"出现 i 次的数字"，
     * 从高到低遍历桶收集前 k 个。时间复杂度 O(n)，但需要额外 O(n) 空间。
     *
     * 备选思路 2：全量排序（O(n log n)）
     * 统计频率后把所有 entry 按频率降序排序，取前 k 个。实现最简单，
     * 但 O(n log n) 不满足题目"必须优于 O(n log n)"的要求。
     */

    public static void main(String[] args) {
        TopKFrequentElements solution = new TopKFrequentElements();

        // 测试用例 1：题目示例
        int[] nums1 = {1, 1, 1, 2, 2, 3};
        int k1 = 2;
        System.out.println("Test 1 输入: " + Arrays.toString(nums1) + ", k = " + k1);
        System.out.println("Test 1 输出: " + Arrays.toString(solution.topKFrequent(nums1, k1)));
        // 期望输出: [1, 2]（顺序任意）

        // 测试用例 2：题目示例（单元素）
        int[] nums2 = {1};
        int k2 = 1;
        System.out.println("Test 2 输入: " + Arrays.toString(nums2) + ", k = " + k2);
        System.out.println("Test 2 输出: " + Arrays.toString(solution.topKFrequent(nums2, k2)));
        // 期望输出: [1]

        // 测试用例 3（边界情况：k = nums 长度，所有元素各不相同，返回全部元素）
        int[] nums3 = {4, 1, -1, 2, 3};
        int k3 = 5;
        System.out.println("Test 3 输入: " + Arrays.toString(nums3) + ", k = " + k3);
        System.out.println("Test 3 输出: " + Arrays.toString(solution.topKFrequent(nums3, k3)));
        // 期望输出: [4, 1, -1, 2, 3]（顺序任意）

        // 测试用例 4（边界情况：所有元素相同）
        int[] nums4 = {5, 5, 5, 5};
        int k4 = 1;
        System.out.println("Test 4 输入: " + Arrays.toString(nums4) + ", k = " + k4);
        System.out.println("Test 4 输出: " + Arrays.toString(solution.topKFrequent(nums4, k4)));
        // 期望输出: [5]

        // 测试用例 5（补充：负数 + 明显的高频元素）
        int[] nums5 = {3, 0, 1, 0};
        int k5 = 1;
        System.out.println("Test 5 输入: " + Arrays.toString(nums5) + ", k = " + k5);
        System.out.println("Test 5 输出: " + Arrays.toString(solution.topKFrequent(nums5, k5)));
        // 期望输出: [0]
    }
}
