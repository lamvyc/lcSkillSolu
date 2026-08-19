package stack.ImplementStackUsingQueues;

import java.util.*;

/**
 * 用队列实现栈
 * <p>
 * 请你仅使用两个队列实现一个后入先出（LIFO）的栈，并支持普通栈的全部四种操作
 * （push、top、pop 和 empty）：
 * - void push(int x) 将元素 x 压入栈顶；
 * - int pop() 移除并返回栈顶元素；
 * - int top() 返回栈顶元素；
 * - boolean empty() 如果栈是空的，返回 true。
 * 说明：只能使用队列的基本操作（push to back、peek/pop from front、size 和 is empty）。
 * </p>
 *
 * <b>示例：</b>
 * <pre>
 * 输入：
 * ["MyStack","push","push","top","pop","empty"]
 * [[],[1],[2],[],[],[]]
 * 输出：
 * [null,null,null,2,2,false]
 * 解释：
 * MyStack myStack = new MyStack();
 * myStack.push(1);
 * myStack.push(2);
 * myStack.top();  // 返回 2
 * myStack.pop();  // 返回 2
 * myStack.empty(); // 返回 false
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/implement-stack-using-queues/">LeetCode 225. 用队列实现栈</a>
 */
public class ImplementStackUsingQueues {

    // 主队列：元素按"栈的顺序"存放，队首即栈顶
    private Deque<Integer> q1;
    // 辅助队列：pop 时临时存放 q1 前 n-1 个元素
    private Deque<Integer> q2;

    /**
     * 初始化栈对象。
     * <p>
     * 双队列法：push 直接入 q1；pop 时把 q1 前 n-1 个元素移到 q2，
     * 取出 q1 中最后一个元素（即栈顶），然后交换 q1/q2 引用，
     * 使 q1 继续作为主队列。top 与 pop 类似但只查看不删除。
     * </p>
     */
    public ImplementStackUsingQueues() {
        // 使用 Deque 接口（ArrayDeque 实现）作为队列：
        // Deque 是接口、更现代且性能更好，Stack 是继承自 Vector 的遗留类
        q1 = new ArrayDeque<>();
        q2 = new ArrayDeque<>();
    }

    /**
     * 将元素 x 压入栈顶。
     *
     * @param x 要压栈的元素
     */
    public void push(int x) {
        // 新元素直接进入主队列 q1 队尾（即"栈底"方向，出栈时会被最后取出）
        q1.offer(x);
    }

    /**
     * 移除并返回栈顶元素。
     * <p>
     * 把 q1 前 n-1 个元素依次移到 q2，q1 中剩下的最后一个元素
     * 就是栈顶元素；取出它之后交换 q1/q2 的引用，保证 q1 始终是主队列。
     * </p>
     *
     * @return 栈顶元素
     */
    public int pop() {
        // 把 q1 前 n-1 个元素移到 q2，最后剩下队首即栈顶
        while (q1.size() > 1) {
            q2.offer(q1.poll());
        }
        // 取出栈顶元素
        int top = q1.poll();
        // 交换 q1/q2 引用：q1 继续作为主队列，q2 变为空辅助队列
        Deque<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
        return top;
    }

    /**
     * 返回栈顶元素。
     * <p>
     * 与 pop 同理把前 n-1 个元素移到 q2，但取出栈顶后要把它放回
     * 主队列（不删除），因此先把栈顶元素存下来，再恢复 q1 的顺序。
     * </p>
     *
     * @return 栈顶元素
     */
    public int top() {
        // 把 q1 前 n-1 个元素移到 q2，最后剩下队首即栈顶
        while (q1.size() > 1) {
            q2.offer(q1.poll());
        }
        // 取出栈顶元素（不删除）
        int top = q1.peek();
        // 把栈顶元素也移入 q2
        q2.offer(q1.poll());
        // 交换 q1/q2 引用：恢复 q1 为包含全部元素的主队列
        Deque<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
        return top;
    }

    /**
     * 如果栈是空的，返回 true。
     *
     * @return 栈是否为空
     */
    public boolean empty() {
        // 主队列为空即栈为空
        return q1.isEmpty();
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        // 按 LeetCode 示例操作序列演示
        ImplementStackUsingQueues myStack = new ImplementStackUsingQueues();
        myStack.push(1);
        System.out.println("push(1)");
        myStack.push(2);
        System.out.println("push(2)");
        System.out.println("top() 输出: " + myStack.top());
        // 期望输出: 2
        System.out.println("pop() 输出: " + myStack.pop());
        // 期望输出: 2
        System.out.println("empty() 输出: " + myStack.empty());
        // 期望输出: false

        System.out.println();

        // 边界用例：连续 push 多次后依次 pop，验证 LIFO 顺序
        ImplementStackUsingQueues stack2 = new ImplementStackUsingQueues();
        stack2.push(1);
        stack2.push(2);
        stack2.push(3);
        System.out.println("连续 push(1,2,3) 后 pop() 输出: " + stack2.pop());
        // 期望输出: 3
        System.out.println("pop() 输出: " + stack2.pop());
        // 期望输出: 2
        System.out.println("pop() 输出: " + stack2.pop());
        // 期望输出: 1
        System.out.println("全部弹出后 empty() 输出: " + stack2.empty());
        // 期望输出: true

        System.out.println();

        // 边界用例：top 不删除元素，多次调用结果一致
        ImplementStackUsingQueues stack3 = new ImplementStackUsingQueues();
        stack3.push(5);
        stack3.push(6);
        System.out.println("push(5,6) 后 top() 输出: " + stack3.top());
        // 期望输出: 6
        System.out.println("再次 top() 输出: " + stack3.top());
        // 期望输出: 6
        System.out.println("top() 后 pop() 输出: " + stack3.pop());
        // 期望输出: 6
    }
}

/*
 * 备选思路：单队列法
 * 只用一个队列：push(x) 时先把 x 入队，再把队列前 n-1 个元素依次
 * 重新入队，使新元素 x 位于队首（即栈顶），pop/top 直接取队首即可。
 * 代价是 push 的时间复杂度为 O(n)。
 */
