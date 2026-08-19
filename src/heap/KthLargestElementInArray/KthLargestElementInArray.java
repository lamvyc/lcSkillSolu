package heap.KthLargestElementInArray;

import java.util.*;

/**
 * 数组中的第K个最大元素
 * <p>
 * 给定整数数组 nums 和整数 k，请返回数组中第 k 个最大的元素。
 * 请注意，你需要找的是数组排序后的第 k 个最大的元素，而不是第 k 个不同的元素。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入: nums = [3,2,1,5,6,4], k = 2
 * 输出: 5
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入: nums = [3,2,3,1,2,4,5,5,6], k = 4
 * 输出: 4
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/kth-largest-element-in-an-array/">LeetCode 215. 数组中的第K个最大元素</a>
 */
public class KthLargestElementInArray {

    /**
     * 返回数组中第 k 个最大的元素。
     * <p>
     * 维护一个大小为 k 的小顶堆（堆顶是堆中最小的元素）：
     * 遍历数组，堆未满时直接加入；堆满后，若新元素大于堆顶（即大于当前"最大的 k 个元素"中的最小值），
     * 则弹出堆顶、把新元素入堆。遍历结束后，堆里保存的就是最大的 k 个元素，
     * 堆顶是其中最小的那个，也就是第 k 大的元素。
     * 为什么是小顶堆？因为我们只关心"最大的 k 个"这个集合的边界（最小值），
     * 用 O(log k) 就能判断新元素有没有资格进入，而不需要把整个数组排序。
     * </p>
     *
     * @param nums 整数数组
     * @param k    第 k 大（1 &lt;= k &lt;= nums.length）
     * @return 数组中第 k 个最大的元素
     */
    public int findKthLargest(int[] nums, int k) {
        // 小顶堆：堆顶永远是堆中最小的元素（Java PriorityQueue 默认就是小顶堆）
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            // 堆未满（少于 k 个）时直接入堆
            if (minHeap.size() < k) {
                minHeap.offer(num);
            } else if (num > minHeap.peek()) {
                // 堆已满：只有比堆顶（当前第 k 大的候选）更大的元素才值得进入
                // 弹出堆顶、新元素入堆，堆自动重新调整，堆内始终是"最大的 k 个元素"
                minHeap.poll();
                minHeap.offer(num);
            }
            // 若 num <= 堆顶，说明它连"最大的 k 个"中最小的都算不上，直接忽略
        }

        // 堆顶就是最大的 k 个元素中最小的那个 = 第 k 大的元素
        return minHeap.peek();
    }

    /*
     * 备选思路 1：快速选择（QuickSelect，平均 O(n)）
     * 类似快速排序的 partition，随机选一个基准，把比基准大的放左边、小的放右边，
     * 根据基准的下标与 n-k 的大小关系只递归一侧，平均时间复杂度 O(n)，
     * 但最坏情况是 O(n^2)，且会原地修改数组。
     *
     * 备选思路 2：排序后取值（O(n log n)）
     * Arrays.sort(nums) 后，第 k 大的元素就是 nums[nums.length - k]。
     * 实现最简单，但 O(n log n) 比堆的 O(n log k) 慢，而且要把整个数组排好序。
     */

    public static void main(String[] args) {
        KthLargestElementInArray solution = new KthLargestElementInArray();

        // 测试用例 1：题目示例
        int[] nums1 = {3, 2, 1, 5, 6, 4};
        int k1 = 2;
        System.out.println("Test 1 输入: " + Arrays.toString(nums1) + ", k = " + k1);
        System.out.println("Test 1 输出: " + solution.findKthLargest(nums1, k1));
        // 期望输出: 5

        // 测试用例 2：题目示例（含重复元素）
        int[] nums2 = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        int k2 = 4;
        System.out.println("Test 2 输入: " + Arrays.toString(nums2) + ", k = " + k2);
        System.out.println("Test 2 输出: " + solution.findKthLargest(nums2, k2));
        // 期望输出: 4

        // 测试用例 3（边界情况：k = 1，第 1 大即最大值）
        int[] nums3 = {7, 3, 9, 1};
        int k3 = 1;
        System.out.println("Test 3 输入: " + Arrays.toString(nums3) + ", k = " + k3);
        System.out.println("Test 3 输出: " + solution.findKthLargest(nums3, k3));
        // 期望输出: 9

        // 测试用例 4（边界情况：k = n，第 n 大即最小值）
        int[] nums4 = {7, 3, 9, 1};
        int k4 = 4;
        System.out.println("Test 4 输入: " + Arrays.toString(nums4) + ", k = " + k4);
        System.out.println("Test 4 输出: " + solution.findKthLargest(nums4, k4));
        // 期望输出: 1

        // 测试用例 5（边界情况：单元素数组）
        int[] nums5 = {5};
        int k5 = 1;
        System.out.println("Test 5 输入: " + Arrays.toString(nums5) + ", k = " + k5);
        System.out.println("Test 5 输出: " + solution.findKthLargest(nums5, k5));
        // 期望输出: 5
    }
}
