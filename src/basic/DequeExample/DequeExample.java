package basic.DequeExample;

import java.util.*;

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
        // 5. 经典刷题场景
        // 括号匹配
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
        // 6. ArrayDeque注意事项
        // =========================
        // 不允许null
        // Deque<Integer> error = new ArrayDeque<>();
        // error.add(null);
        // 报错：NullPointerException
    }
}
