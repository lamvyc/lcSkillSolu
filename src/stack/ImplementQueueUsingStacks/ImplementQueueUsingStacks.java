package stack.ImplementQueueUsingStacks;

import java.util.*;

/**
 * 用栈实现队列
 * <p>
 * 请你仅使用两个栈实现先入先出队列。队列应当支持一般队列支持的所有操作
 * （push、pop、peek、empty）：
 * - void push(int x) 将元素 x 推到队列的末尾；
 * - int pop() 从队列的开头移除并返回元素；
 * - int peek() 返回队列开头的元素；
 * - boolean empty() 若队列为空，返回 true。
 * 说明：只能使用标准的栈操作（push 到顶部、从顶部弹出、peek 栈顶）。
 * </p>
 *
 * <b>示例：</b>
 * <pre>
 * 输入：
 * ["MyQueue","push","push","peek","pop","empty"]
 * [[],[1],[2],[],[],[]]
 * 输出：
 * [null,null,null,1,1,false]
 * 解释：
 * MyQueue myQueue = new MyQueue();
 * myQueue.push(1); // queue is: [1]
 * myQueue.push(2); // queue is: [1, 2]（最左边是队首）
 * myQueue.peek();  // 返回 1
 * myQueue.pop();   // 返回 1，queue is: [2]
 * myQueue.empty(); // 返回 false
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/implement-queue-using-stacks/">LeetCode 232. 用栈实现队列</a>
 */
public class ImplementQueueUsingStacks {

    // 入队栈：push 时元素一律进入 inStack
    private Deque<Integer> inStack;
    // 出队栈：pop/peek 时若 outStack 为空，先把 inStack 全部倒入 outStack（翻转顺序）
    private Deque<Integer> outStack;

    /**
     * 初始化队列对象。
     * <p>
     * 双栈法：push 一律进 inStack；pop/peek 时若 outStack 为空，
     * 把 inStack 中的元素全部弹出并压入 outStack（顺序被翻转），
     * 此时 outStack 栈顶就是队首元素。每个元素至多被"倒入"一次，
     * 因此每个操作的平均（摊还）时间复杂度为 O(1)。
     * </p>
     */
    public ImplementQueueUsingStacks() {
        // 使用 Deque 接口（ArrayDeque 实现）作为栈：
        // Deque 是接口、更现代且性能更好，Stack 是继承自 Vector 的遗留类
        inStack = new ArrayDeque<>();
        outStack = new ArrayDeque<>();
    }

    /**
     * 将元素 x 推到队列的末尾。
     *
     * @param x 要入队的元素
     */
    public void push(int x) {
        // 新元素一律压入 inStack，暂不关心顺序
        inStack.push(x);
    }

    /**
     * 从队列的开头移除并返回元素。
     * <p>
     * 若 outStack 为空，先把 inStack 全部倒入 outStack（栈的
     * 后进先出特性使元素顺序翻转，inStack 栈底元素变成 outStack 栈顶，
     * 即队首元素），再从 outStack 弹出。
     * </p>
     *
     * @return 队首元素
     */
    public int pop() {
        // 出队前确保 outStack 中有元素（必要时翻转）
        transferIfNeeded();
        // outStack 栈顶即队首元素，弹出并返回
        return outStack.pop();
    }

    /**
     * 返回队列开头的元素。
     * <p>
     * 与 pop 同理，先确保 outStack 中有元素，但只查看不弹出。
     * </p>
     *
     * @return 队首元素
     */
    public int peek() {
        // 出队前确保 outStack 中有元素（必要时翻转）
        transferIfNeeded();
        // 只查看 outStack 栈顶，不弹出
        return outStack.peek();
    }

    /**
     * 若队列为空，返回 true。
     * <p>
     * 两个栈都为空时队列才为空。
     * </p>
     *
     * @return 队列是否为空
     */
    public boolean empty() {
        // inStack 与 outStack 同时为空才是空队列
        return inStack.isEmpty() && outStack.isEmpty();
    }

    /**
     * 辅助方法：若 outStack 为空，把 inStack 中所有元素弹出并压入 outStack。
     * <p>
     * 栈的 LIFO 特性使元素顺序整体翻转，inStack 栈底（最早的队首）
     * 变成 outStack 栈顶，从而可以用 outStack 模拟出队。
     * </p>
     */
    private void transferIfNeeded() {
        // 仅在 outStack 为空时执行一次翻转
        if (outStack.isEmpty()) {
            // 把 inStack 的元素逐个弹出压入 outStack，顺序被反转
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        // 按 LeetCode 示例操作序列演示
        ImplementQueueUsingStacks myQueue = new ImplementQueueUsingStacks();
        myQueue.push(1);
        System.out.println("push(1)");
        myQueue.push(2);
        System.out.println("push(2)");
        System.out.println("peek() 输出: " + myQueue.peek());
        // 期望输出: 1
        System.out.println("pop() 输出: " + myQueue.pop());
        // 期望输出: 1
        System.out.println("empty() 输出: " + myQueue.empty());
        // 期望输出: false

        System.out.println();

        // 边界用例：连续 push 多次后一次性 pop 全部元素
        ImplementQueueUsingStacks queue2 = new ImplementQueueUsingStacks();
        queue2.push(1);
        queue2.push(2);
        queue2.push(3);
        System.out.println("连续 push(1,2,3) 后 pop() 输出: " + queue2.pop());
        // 期望输出: 1
        System.out.println("pop() 输出: " + queue2.pop());
        // 期望输出: 2
        System.out.println("pop() 输出: " + queue2.pop());
        // 期望输出: 3
        System.out.println("全部弹出后 empty() 输出: " + queue2.empty());
        // 期望输出: true

        System.out.println();

        // 边界用例：pop 之后再次 push，验证新元素排在队尾
        ImplementQueueUsingStacks queue3 = new ImplementQueueUsingStacks();
        queue3.push(1);
        queue3.push(2);
        System.out.println("push(1,2) 后 pop() 输出: " + queue3.pop());
        // 期望输出: 1
        queue3.push(3);
        System.out.println("再 push(3) 后 peek() 输出: " + queue3.peek());
        // 期望输出: 2
        System.out.println("peek() 后 pop() 输出: " + queue3.pop());
        // 期望输出: 2
    }
}

/*
 * 复杂度说明（摊还 O(1)）：
 * 每个元素只会被压入 inStack 一次、倒入 outStack 一次、再从 outStack 弹出一次，
 * 把三次 O(1) 操作平均到 n 个连续操作上，每个操作的平均时间复杂度为 O(1)。
 */
