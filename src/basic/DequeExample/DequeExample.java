package basic.DequeExample;

import java.util.*;

/**
 * ArrayDeque 刷题速查（栈 + 队列）
 *
 * 索引：
 * 1. 最小知识 —— 为什么用 ArrayDeque，不用 Stack / LinkedList
 * 2. 高频 API
 *    - 作为栈：push / pop / peek
 *    - 作为队列：offer / poll / peek
 *    - 双端操作：addFirst / addLast / removeFirst / removeLast / peekFirst / peekLast
 *    - 完整方法族：offerFirst / offerLast / pollFirst / pollLast
 * 3. 经典套路
 *    - 括号匹配
 *    - 单调栈：下一个更大元素
 *    - 单调队列：滑动窗口最大值
 * 4. 面试坑
 *    - 不允许 null 元素
 *    - 空栈 / 空队列时 peek 返回 null，pop / remove 抛异常
 *    - offer / poll 失败返回 null，add / remove 失败抛异常
 */
public class DequeExample {
    public static void main(String[] args) {
        // =========================
        // 1. ArrayDeque作为栈 Stack
        // 后进先出 LIFO
        // =========================
        Deque<Integer> stack = new ArrayDeque<>();
        // 入栈
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("栈内容: " + stack);
        // 输出：栈内容: [3, 2, 1]

        // 出栈
        int top = stack.pop();
        System.out.println("弹出: " + top + ", 剩余: " + stack);
        // 输出：弹出: 3, 剩余: [2, 1]

        // 查看栈顶，不删除
        System.out.println("栈顶: " + stack.peek());
        // 输出：栈顶: 2

        // =========================
        // 2. ArrayDeque作为队列 Queue
        // 先进先出 FIFO
        // =========================
        Deque<Integer> queue = new ArrayDeque<>();
        // 入队（尾部添加）
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        System.out.println("队列内容: " + queue);
        // 输出：队列内容: [1, 2, 3]

        // 出队（头部删除）
        int head = queue.poll();
        System.out.println("出队: " + head + ", 剩余: " + queue);
        // 输出：出队: 1, 剩余: [2, 3]

        // =========================
        // 3. 双端队列 Deque
        // 两端都可以操作
        // =========================
        Deque<Integer> deque = new ArrayDeque<>();
        // 头部添加
        deque.addFirst(10);
        // 尾部添加
        deque.addLast(20);
        deque.addLast(30);
        System.out.println("双端队列: " + deque);
        // 输出：双端队列: [10, 20, 30]

        // 删除头部
        deque.removeFirst();
        // 删除尾部
        deque.removeLast();
        System.out.println("删除两端后: " + deque);
        // 输出：删除两端后: []

        // =========================
        // 4. 查看两端元素
        // =========================
        Deque<String> names = new ArrayDeque<>();
        names.add("A");
        names.add("B");
        names.add("C");
        System.out.println("头元素: " + names.peekFirst());
        // 输出：头元素: A
        System.out.println("尾元素: " + names.peekLast());
        // 输出：尾元素: C

        // =========================
        // 5. 完整方法族 offer / poll
        // 单调队列必备：offerLast / pollLast / pollFirst
        // =========================
        Deque<Integer> full = new ArrayDeque<>();
        full.offerFirst(1);    // 头部入队
        full.offerLast(2);     // 尾部入队
        full.offerLast(3);
        System.out.println("offer后: " + full);
        // 输出：offer后: [1, 2, 3]

        int first = full.pollFirst();  // 头部出队
        int last = full.pollLast();    // 尾部出队（单调队列核心操作）
        System.out.println("pollFirst: " + first + ", pollLast: " + last + ", 剩余: " + full);
        // 输出：pollFirst: 1, pollLast: 3, 剩余: [2]

        // =========================
        // 6. 经典套路 1：括号匹配
        // =========================
        String str = "()[]{}";
        Deque<Character> brackets = new ArrayDeque<>();
        for (char c : str.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                brackets.push(c);
            } else {
                if (!brackets.isEmpty()) {
                    brackets.pop();
                }
            }
        }
        System.out.println("括号是否匹配: " + brackets.isEmpty());
        // 输出：括号是否匹配: true

        // =========================
        // 7. 经典套路 2：单调栈
        // 下一个更大元素（LeetCode 496）
        // 栈内保持递减（从栈底到栈顶），存下标
        // =========================
        int[] nums = {2, 1, 4, 3};
        int[] nextGreater = new int[nums.length];
        Arrays.fill(nextGreater, -1);
        Deque<Integer> monoStack = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            while (!monoStack.isEmpty() && nums[monoStack.peek()] < nums[i]) {
                int idx = monoStack.pop();
                nextGreater[idx] = nums[i];
            }
            monoStack.push(i);
        }
        System.out.println("下一个更大元素: " + Arrays.toString(nextGreater));
        // 输出：下一个更大元素: [4, 4, -1, -1]
        // 技巧：栈存下标，遇到更大的就弹出并记录答案

        // =========================
        // 8. 经典套路 3：单调队列
        // 滑动窗口最大值（LeetCode 239）
        // 队列存下标，从队头到队尾单调递减
        // =========================
        int[] winNums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        Deque<Integer> monoQueue = new ArrayDeque<>();
        List<Integer> maxList = new ArrayList<>();
        for (int i = 0; i < winNums.length; i++) {
            // 队头下标滑出窗口范围则删除
            while (!monoQueue.isEmpty() && monoQueue.peekFirst() <= i - k) {
                monoQueue.pollFirst();
            }
            // 从队尾删掉所有比当前元素小的（它们不可能成为窗口最大值）
            while (!monoQueue.isEmpty() && winNums[monoQueue.peekLast()] <= winNums[i]) {
                monoQueue.pollLast();
            }
            monoQueue.offerLast(i);
            if (i >= k - 1) {
                maxList.add(winNums[monoQueue.peekFirst()]);
            }
        }
        System.out.println("滑动窗口最大值: " + maxList);
        // 输出：滑动窗口最大值: [3, 3, 5, 5, 6, 7]

        // =========================
        // 9. ArrayDeque注意事项
        // =========================
        // 不允许null
        // Deque<Integer> error = new ArrayDeque<>();
        // error.add(null);
        // 报错：NullPointerException

        // 空栈/空队列：peek 返回 null，pop/remove 抛 NoSuchElementException
        // Deque<Integer> emptyDeque = new ArrayDeque<>();
        // emptyDeque.pop();   // 报错：NoSuchElementException
        // emptyDeque.poll();  // 返回 null，安全
        // 刷题统一用 isEmpty() 判断空，不要依赖 peek 返回 null
    }
}