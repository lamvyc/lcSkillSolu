/**
 * 最小栈
 *
 * 设计一个支持 push、pop、top 操作，并能在常数时间内检索到最小元素的栈。
 * 实现 MinStack 类：
 * - MinStack() 初始化栈对象；
 * - push(val) 将元素 val 推入栈；
 * - pop() 删除栈顶元素；
 * - top() 获取栈顶元素；
 * - getMin() 检索栈中的最小元素。
 * 要求 getMin 的时间复杂度为 O(1)。
 *
 * @example
 * 输入：
 * ["MinStack","push","push","push","getMin","pop","top","getMin"]
 * [[],[-2],[0],[-3],[],[],[],[]]
 * 输出：
 * [null,null,null,null,-3,null,0,-2]
 * 解释：
 * minStack.push(-2); minStack.push(0); minStack.push(-3);
 * minStack.getMin(); --> 返回 -3
 * minStack.pop();
 * minStack.top();    --> 返回 0
 * minStack.getMin(); --> 返回 -2
 */

/**
 * 初始化栈对象。
 * 双栈法：数据栈 stack 存所有元素；辅助栈 minStack 与 stack 同步
 * 压入/弹出，其栈顶始终保存当前栈内元素的最小值。push 时 minStack
 * 压入 min(val, 当前最小值)，pop 时两栈同时弹出，
 * 因此 getMin 只需 O(1) 查看 minStack 栈顶。
 */
var MinStack = function() {
    // 数据栈：存储所有元素
    this.stack = [];
    // 辅助栈：栈顶始终是当前栈中的最小元素
    this.minStack = [];
};

/**
 * 将元素 val 推入栈。
 * @param {number} val - 要入栈的元素
 */
MinStack.prototype.push = function(val) {
    // 数据栈正常入栈
    this.stack.push(val);
    // 辅助栈压入 min(val, 当前最小值)：
    // 若辅助栈为空，则当前元素就是最小值；否则与栈顶（当前最小值）比较取较小者
    if (this.minStack.length === 0) {
        this.minStack.push(val);
    } else {
        const curMin = this.minStack[this.minStack.length - 1];
        this.minStack.push(Math.min(val, curMin));
    }
};

/**
 * 删除栈顶元素。
 * 数据栈与辅助栈同步弹出，保证辅助栈栈顶仍然是剩余元素的最小值。
 */
MinStack.prototype.pop = function() {
    // 两栈同步弹出
    this.stack.pop();
    this.minStack.pop();
};

/**
 * 获取栈顶元素。
 * @return {number} 栈顶元素
 */
MinStack.prototype.top = function() {
    // 数据栈栈顶即栈顶元素
    return this.stack[this.stack.length - 1];
};

/**
 * 检索栈中的最小元素。
 * @return {number} 栈中最小元素
 */
MinStack.prototype.getMin = function() {
    // 辅助栈栈顶始终是当前最小值，O(1) 直接返回
    return this.minStack[this.minStack.length - 1];
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 155. 最小栈 测试 ===\n');

    // 按 LeetCode 示例操作序列演示：
    // push(-2) -> push(0) -> push(-3) -> getMin() -> pop() -> top() -> getMin()
    const minStack = new MinStack();
    minStack.push(-2);
    console.log('push(-2)');
    minStack.push(0);
    console.log('push(0)');
    minStack.push(-3);
    console.log('push(-3)');
    console.log('getMin() 输出:', minStack.getMin());
    // 期望输出: -3
    minStack.pop();
    console.log('pop()');
    console.log('top() 输出:', minStack.top());
    // 期望输出: 0
    console.log('getMin() 输出:', minStack.getMin());
    // 期望输出: -2

    console.log();

    // 边界用例：压入相等的元素，弹出其中一个后最小值不变
    const equal = new MinStack();
    equal.push(1);
    equal.push(1);
    equal.push(1);
    console.log('压入 [1,1,1] 后 getMin() 输出:', equal.getMin());
    // 期望输出: 1
    equal.pop();
    console.log('pop() 一次后 getMin() 输出:', equal.getMin());
    // 期望输出: 1
    equal.pop();
    console.log('pop() 两次后 getMin() 输出:', equal.getMin());
    // 期望输出: 1

    console.log();

    // 边界用例：只压入一个元素后获取栈顶与最小值
    const single = new MinStack();
    single.push(-1);
    console.log('push(-1) 后 top() 输出:', single.top());
    // 期望输出: -1
    console.log('push(-1) 后 getMin() 输出:', single.getMin());
    // 期望输出: -1
})();
