package basic.PriorityQueueExample;

import java.util.*;

/**
 * PriorityQueue 刷题速查（堆）
 *
 * 索引：
 * 1. 最小知识 —— 小根堆 / 大根堆，offer / poll / peek
 * 2. 高频 API
 *    - offer / poll / peek / size / isEmpty
 *    - offer/poll 失败返回 null，add/remove 失败抛异常（刷题统一用 offer/poll）
 *    - Comparator.reverseOrder() 大根堆简洁写法
 *    - Comparator.comparingInt 按对象字段排序
 * 3. 经典套路
 *    - TopK 最大：小根堆维护，超 K 删堆顶
 *    - TopK 最小：大根堆维护，超 K 删堆顶
 *    - 自定义对象排序
 * 4. 面试坑
 *    - PriorityQueue 不是完全有序：只有 peek/poll 保证堆顶最优
 *    - contains / remove(Object) 是 O(n)，不是 O(log n)
 *    - 堆内元素不要修改优先级字段，否则堆序失效
 */
public class PriorityQueueExample {
    public static void main(String[] args) {
        // =========================
        // 1. 默认小根堆
        // 最小值在堆顶
        // =========================
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(5);
        minHeap.offer(1);
        minHeap.offer(3);
        System.out.println("小根堆顶: " + minHeap.peek());
        // 输出：小根堆顶: 1

        // 查看大小
        System.out.println("堆大小: " + minHeap.size());
        // 输出：堆大小: 3

        // 删除堆顶
        int min = minHeap.poll();
        System.out.println("删除最小值: " + min + ", 剩余:" + minHeap);
        // 输出：删除最小值:1,剩余:[3,5]

        // =========================
        // 2. 大根堆
        // 最大值在堆顶
        // =========================
        // 写法A：lambda（功能正确）
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        // 写法B：Comparator.reverseOrder()（推荐，语义清晰，避免 int 溢出）
        PriorityQueue<Integer> maxHeap2 = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap2.offer(5);
        maxHeap2.offer(1);
        maxHeap2.offer(3);
        System.out.println("大根堆顶: " + maxHeap2.peek());
        // 输出：大根堆顶:5

        // =========================
        // 3. TopK问题
        // 找最大的K个元素
        // 小根堆维护
        // =========================
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 3;
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int num : nums) {
            heap.offer(num);
            // 超过k个，删除最小值
            if (heap.size() > k) {
                heap.poll();
            }
        }
        System.out.println("最大的" + k + "个元素:" + heap);
        // 输出：最大的3个元素:[4,5,6]

        // =========================
        // 4. TopK问题
        // 找最小的K个元素
        // 大根堆维护
        // =========================
        PriorityQueue<Integer> smallHeap = new PriorityQueue<>(Comparator.reverseOrder());
        int k2 = 3;
        for (int num : nums) {
            smallHeap.offer(num);
            if (smallHeap.size() > k2) {
                smallHeap.poll();
            }
        }
        System.out.println("最小的" + k2 + "个元素:" + smallHeap);
        // 输出：最小的3个元素:[3,2,1]

        // =========================
        // 5. 自定义对象排序
        // Comparator.comparingInt 简洁写法
        // =========================
        class User {
            String name;
            int score;

            User(String name, int score) {
                this.name = name;
                this.score = score;
            }

            public String toString() {
                return name + ":" + score;
            }
        }

        // 按 score 降序（comparingInt 升序 + reversed() 降序）
        PriorityQueue<User> userQueue = new PriorityQueue<>(
                Comparator.comparingInt((User u) -> u.score).reversed());
        userQueue.offer(new User("Tom", 80));
        userQueue.offer(new User("Jack", 95));
        userQueue.offer(new User("Bob", 70));
        System.out.println("最高分:" + userQueue.peek());
        // 输出：最高分:Jack:95

        // =========================
        // 6. 遍历注意
        // PriorityQueue不是完全排序
        // =========================
        System.out.println("堆内容:" + userQueue);
        // 注意：输出顺序不代表排序结果，只有peek/poll保证堆顶最优

        // =========================
        // 7. 常用判断
        // =========================
        System.out.println("是否为空:" + heap.isEmpty());
        // 输出：是否为空:false

        // =========================
        // 8. 面试坑 1：contains / remove(Object) 是 O(n)
        // PriorityQueue 只有 offer/poll/peek 保证 O(log n)
        // contains 和 remove(Object) 需要线性扫描，不是堆操作
        // 需要频繁判断存在时，另外用一个 HashSet 维护
        // =========================
        PriorityQueue<Integer> pq = new PriorityQueue<>(Arrays.asList(4, 5, 6));
        System.out.println("contains 是 O(n): " + pq.contains(5));
        // 输出：contains 是 O(n): true

        // =========================
        // 9. 面试坑 2：修改堆内元素的优先级字段会破坏堆序
        // 堆不会自动重新调整，重新 offer/poll 也不会恢复
        // 如果需要修改，先 remove 再重新 offer
        // =========================
        // User u = new User("Tom", 80);
        // pqUser.offer(u);
        // u.score = 100;   // 堆序已破坏，peek 可能不是最大值

        // =========================
        // 10. 面试坑 3：offer/poll vs add/remove
        // 容量满时 add 抛 IllegalStateException，offer 返回 false
        // 空堆时 remove 抛 NoSuchElementException，poll 返回 null
        // 刷题统一用 offer / poll，配合 isEmpty() 判断
        // =========================
        PriorityQueue<Integer> emptyPq = new PriorityQueue<>();
        // emptyPq.remove();  // 报错：NoSuchElementException
        Integer nullVal = emptyPq.poll();
        System.out.println("poll空堆: " + nullVal);
        // 输出：poll空堆: null
    }
}