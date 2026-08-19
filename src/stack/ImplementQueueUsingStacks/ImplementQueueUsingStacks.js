/**
 * 用栈实现队列
 *
 * 请你仅使用两个栈实现先入先出队列。队列应当支持一般队列支持的所有操作
 * （push、pop、peek、empty）：
 * - push(x) 将元素 x 推到队列的末尾；
 * - pop() 从队列的开头移除并返回元素；
 * - peek() 返回队列开头的元素；
 * - empty() 若队列为空，返回 true。
 *
 * @example
 * 输入：
 * ["MyQueue","push","push","peek","pop","empty"]
 * [[],[1],[2],[],[],[]]
 * 输出：
 * [null,null,null,1,1,false]
 * 解释：
 * myQueue.push(1); // queue is: [1]
 * myQueue.push(2); // queue is: [1, 2]（最左边是队首）
 * myQueue.peek();  // 返回 1
 * myQueue.pop();   // 返回 1，queue is: [2]
 * myQueue.empty(); // 返回 false
 */

/**
 * 初始化队列对象。
 * 双栈法：push 一律进 inStack；pop/peek 时若 outStack 为空，
 * 把 inStack 中的元素全部弹出并压入 outStack（顺序被翻转），
 * 此时 outStack 栈顶就是队首元素。每个元素至多被"倒入"一次，
 * 因此每个操作的平均（摊还）时间复杂度为 O(1)。
 */
var ImplementQueueUsingStacks = function() {
    // 入队栈：push 时元素一律进入 inStack
    this.inStack = [];
    // 出队栈：pop/peek 时若 outStack 为空，先把 inStack 全部倒入 outStack（翻转顺序）
    this.outStack = [];
};

/**
 * 将元素 x 推到队列的末尾。
 * @param {number} x - 要入队的元素
 */
ImplementQueueUsingStacks.prototype.push = function(x) {
    // 新元素一律压入 inStack，暂不关心顺序
    this.inStack.push(x);
};

/**
 * 辅助方法：若 outStack 为空，把 inStack 中所有元素弹出并压入 outStack。
 * 栈的 LIFO 特性使元素顺序整体翻转，inStack 栈底（最早的队首）
 * 变成 outStack 栈顶，从而可以用 outStack 模拟出队。
 */
ImplementQueueUsingStacks.prototype.transferIfNeeded = function() {
    // 仅在 outStack 为空时执行一次翻转
    if (this.outStack.length === 0) {
        // 把 inStack 的元素逐个弹出压入 outStack，顺序被反转
        while (this.inStack.length > 0) {
            this.outStack.push(this.inStack.pop());
        }
    }
};

/**
 * 从队列的开头移除并返回元素。
 * 若 outStack 为空，先把 inStack 全部倒入 outStack（栈的后进先出特性
 * 使元素顺序翻转，inStack 栈底元素变成 outStack 栈顶，即队首元素），
 * 再从 outStack 弹出。
 * @return {number} 队首元素
 */
ImplementQueueUsingStacks.prototype.pop = function() {
    // 出队前确保 outStack 中有元素（必要时翻转）
    this.transferIfNeeded();
    // outStack 栈顶即队首元素，弹出并返回
    return this.outStack.pop();
};

/**
 * 返回队列开头的元素。
 * 与 pop 同理，先确保 outStack 中有元素，但只查看不弹出。
 * @return {number} 队首元素
 */
ImplementQueueUsingStacks.prototype.peek = function() {
    // 出队前确保 outStack 中有元素（必要时翻转）
    this.transferIfNeeded();
    // 只查看 outStack 栈顶，不弹出
    return this.outStack[this.outStack.length - 1];
};

/**
 * 若队列为空，返回 true。
 * 两个栈都为空时队列才为空。
 * @return {boolean} 队列是否为空
 */
ImplementQueueUsingStacks.prototype.empty = function() {
    // inStack 与 outStack 同时为空才是空队列
    return this.inStack.length === 0 && this.outStack.length === 0;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 232. 用栈实现队列 测试 ===\n');

    // 按 LeetCode 示例操作序列演示
    const myQueue = new ImplementQueueUsingStacks();
    myQueue.push(1);
    console.log('push(1)');
    myQueue.push(2);
    console.log('push(2)');
    console.log('peek() 输出:', myQueue.peek());
    // 期望输出: 1
    console.log('pop() 输出:', myQueue.pop());
    // 期望输出: 1
    console.log('empty() 输出:', myQueue.empty());
    // 期望输出: false

    console.log();

    // 边界用例：连续 push 多次后一次性 pop 全部元素
    const queue2 = new ImplementQueueUsingStacks();
    queue2.push(1);
    queue2.push(2);
    queue2.push(3);
    console.log('连续 push(1,2,3) 后 pop() 输出:', queue2.pop());
    // 期望输出: 1
    console.log('pop() 输出:', queue2.pop());
    // 期望输出: 2
    console.log('pop() 输出:', queue2.pop());
    // 期望输出: 3
    console.log('全部弹出后 empty() 输出:', queue2.empty());
    // 期望输出: true

    console.log();

    // 边界用例：pop 之后再次 push，验证新元素排在队尾
    const queue3 = new ImplementQueueUsingStacks();
    queue3.push(1);
    queue3.push(2);
    console.log('push(1,2) 后 pop() 输出:', queue3.pop());
    // 期望输出: 1
    queue3.push(3);
    console.log('再 push(3) 后 peek() 输出:', queue3.peek());
    // 期望输出: 2
    console.log('peek() 后 pop() 输出:', queue3.pop());
    // 期望输出: 2
})();
