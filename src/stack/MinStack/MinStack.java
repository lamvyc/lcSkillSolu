package stack.MinStack;

import java.util.*;

/**
 * 最小栈
 * <p>
 * 设计一个支持 push、pop、top 操作，并能在常数时间内检索到最小元素的栈。
 * 实现 MinStack 类：
 * - MinStack() 初始化栈对象；
 * - void push(int val) 将元素 val 推入栈；
 * - void pop() 删除栈顶元素；
 * - int top() 获取栈顶元素；
 * - int getMin() 检索栈中的最小元素。
 * 要求 getMin 的时间复杂度为 O(1)。
 * </p>
 *
 * <b>示例：</b>
 * <pre>
 * 输入：
 * ["MinStack","push","push","push","getMin","pop","top","getMin"]
 * [[],[-2],[0],[-3],[],[],[],[]]
 * 输出：
 * [null,null,null,null,-3,null,0,-2]
 * 解释：
 * MinStack minStack = new MinStack();
 * minStack.push(-2);
 * minStack.push(0);
 * minStack.push(-3);
 * minStack.getMin(); --&gt; 返回 -3
 * minStack.pop();
 * minStack.top();    --&gt; 返回 0
 * minStack.getMin(); --&gt; 返回 -2
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/min-stack/">LeetCode 155. 最小栈</a>
 */
public class MinStack {

    // 数据栈：存储所有元素
    private Deque<Integer> stack;
    // 辅助栈：栈顶始终是当前栈中的最小元素
    private Deque<Integer> minStack;

    /**
     * 初始化栈对象。
     * <p>
     * 双栈法：数据栈 stack 存所有元素；辅助栈 minStack 与 stack 同步
     * 压入/弹出，其栈顶始终保存当前栈内元素的最小值。push 时 minStack
     * 压入 min(val, 当前最小值)，pop 时两栈同时弹出，
     * 因此 getMin 只需 O(1) 查看 minStack 栈顶。
     * </p>
     */
    public MinStack() {
        // 使用 Deque 接口（ArrayDeque 实现）作为栈：
        // Deque 是接口、更现代且性能更好，Stack 是继承自 Vector 的遗留类
        stack = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
    }

    /**
     * 将元素 val 推入栈。
     *
     * @param val 要入栈的元素
     */
    public void push(int val) {
        // 数据栈正常入栈
        stack.push(val);
        // 辅助栈压入 min(val, 当前最小值)：
        // 若辅助栈为空，则当前元素就是最小值；否则与栈顶（当前最小值）比较取较小者
        if (minStack.isEmpty()) {
            minStack.push(val);
        } else {
            minStack.push(Math.min(val, minStack.peek()));
        }
    }

    /**
     * 删除栈顶元素。
     * <p>
     * 数据栈与辅助栈同步弹出，保证两个栈的高度始终一致，
     * 辅助栈栈顶仍然是剩余元素的最小值。
     * </p>
     */
    public void pop() {
        // 两栈同步弹出
        stack.pop();
        minStack.pop();
    }

    /**
     * 获取栈顶元素。
     *
     * @return 栈顶元素
     */
    public int top() {
        // 数据栈栈顶即栈顶元素
        return stack.peek();
    }

    /**
     * 检索栈中的最小元素。
     *
     * @return 栈中最小元素
     */
    public int getMin() {
        // 辅助栈栈顶始终是当前最小值，O(1) 直接返回
        return minStack.peek();
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        // 按 LeetCode 示例操作序列演示：
        // push(-2) -> push(0) -> push(-3) -> getMin() -> pop() -> top() -> getMin()
        MinStack minStack = new MinStack();
        minStack.push(-2);
        System.out.println("push(-2)");
        minStack.push(0);
        System.out.println("push(0)");
        minStack.push(-3);
        System.out.println("push(-3)");
        System.out.println("getMin() 输出: " + minStack.getMin());
        // 期望输出: -3
        minStack.pop();
        System.out.println("pop()");
        System.out.println("top() 输出: " + minStack.top());
        // 期望输出: 0
        System.out.println("getMin() 输出: " + minStack.getMin());
        // 期望输出: -2

        System.out.println();

        // 边界用例：压入相等的元素，弹出其中一个后最小值不变
        MinStack equal = new MinStack();
        equal.push(1);
        equal.push(1);
        equal.push(1);
        System.out.println("压入 [1,1,1] 后 getMin() 输出: " + equal.getMin());
        // 期望输出: 1
        equal.pop();
        System.out.println("pop() 一次后 getMin() 输出: " + equal.getMin());
        // 期望输出: 1
        equal.pop();
        System.out.println("pop() 两次后 getMin() 输出: " + equal.getMin());
        // 期望输出: 1

        System.out.println();

        // 边界用例：只压入一个元素后获取栈顶与最小值
        MinStack single = new MinStack();
        single.push(-1);
        System.out.println("push(-1) 后 top() 输出: " + single.top());
        // 期望输出: -1
        System.out.println("push(-1) 后 getMin() 输出: " + single.getMin());
        // 期望输出: -1
    }
}

/*
 * 备选思路 1：单栈存 (val, min) 对
 * 栈中每个元素都存一个长度为 2 的数组 int[]{val, min}，
 * push 时当前最小值 = min(val, 栈顶元素的 min)，省去辅助栈。
 *
 * 备选思路 2：差值法
 * 栈中只存 val 与当前最小值的差值 diff = val - min，通过 diff 的符号
 * 反推真实值与最小值，理论上可以把额外空间压缩到 O(1)（需考虑整型溢出）。
 */
