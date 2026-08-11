package basic.PriorityQueueExample;

import java.util.*;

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
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        maxHeap.offer(5);
        maxHeap.offer(1);
        maxHeap.offer(3);
        System.out.println("大根堆顶: " + maxHeap.peek());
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
        PriorityQueue<Integer> smallHeap = new PriorityQueue<>((a, b) -> b - a);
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

        PriorityQueue<User> userQueue = new PriorityQueue<>((a, b) -> b.score - a.score);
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
    }
}
