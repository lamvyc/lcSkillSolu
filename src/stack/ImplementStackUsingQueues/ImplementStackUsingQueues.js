/**
 * 用队列实现栈
 *
 * 请你仅使用两个队列实现一个后入先出（LIFO）的栈，并支持普通栈的全部四种操作
 * （push、top、pop 和 empty）：
 * - push(x) 将元素 x 压入栈顶；
 * - pop() 移除并返回栈顶元素；
 * - top() 返回栈顶元素；
 * - empty() 如果栈是空的，返回 true。
 *
 * @example
 * 输入：
 * ["MyStack","push","push","top","pop","empty"]
 * [[],[1],[2],[],[],[]]
 * 输出：
 * [null,null,null,2,2,false]
 * 解释：
 * myStack.push(1);
 * myStack.push(2);
 * myStack.top();  // 返回 2
 * myStack.pop();  // 返回 2
 * myStack.empty(); // 返回 false
 */

/**
 * 初始化栈对象。
 * 双队列法：push 直接入 q1；pop 时把 q1 前 n-1 个元素移到 q2，
 * 取出 q1 中最后一个元素（即栈顶），然后交换 q1/q2 引用，
 * 使 q1 继续作为主队列。top 与 pop 类似但只查看不删除。
 */
var ImplementStackUsingQueues = function() {
    // 主队列：元素按"栈的顺序"存放，队首即栈顶
    this.q1 = [];
    // 辅助队列：pop 时临时存放 q1 前 n-1 个元素
    this.q2 = [];
};

/**
 * 将元素 x 压入栈顶。
 * @param {number} x - 要压栈的元素
 */
ImplementStackUsingQueues.prototype.push = function(x) {
    // 新元素直接进入主队列 q1 队尾（即"栈底"方向，出栈时会被最后取出）
    this.q1.push(x);
};

/**
 * 移除并返回栈顶元素。
 * 把 q1 前 n-1 个元素依次移到 q2，q1 中剩下的最后一个元素就是栈顶元素；
 * 取出它之后交换 q1/q2 的引用，保证 q1 始终是主队列。
 * @return {number} 栈顶元素
 */
ImplementStackUsingQueues.prototype.pop = function() {
    // 把 q1 前 n-1 个元素移到 q2，最后剩下队首即栈顶
    while (this.q1.length > 1) {
        this.q2.push(this.q1.shift());
    }
    // 取出栈顶元素
    const top = this.q1.shift();
    // 交换 q1/q2 引用：q1 继续作为主队列，q2 变为空辅助队列
    const temp = this.q1;
    this.q1 = this.q2;
    this.q2 = temp;
    return top;
};

/**
 * 返回栈顶元素。
 * 与 pop 同理把前 n-1 个元素移到 q2，但取出栈顶后要把它放回主队列（不删除），
 * 因此先把栈顶元素存下来，再恢复 q1 的顺序。
 * @return {number} 栈顶元素
 */
ImplementStackUsingQueues.prototype.top = function() {
    // 把 q1 前 n-1 个元素移到 q2，最后剩下队首即栈顶
    while (this.q1.length > 1) {
        this.q2.push(this.q1.shift());
    }
    // 取出栈顶元素（不删除）
    const top = this.q1[0];
    // 把栈顶元素也移入 q2
    this.q2.push(this.q1.shift());
    // 交换 q1/q2 引用：恢复 q1 为包含全部元素的主队列
    const temp = this.q1;
    this.q1 = this.q2;
    this.q2 = temp;
    return top;
};

/**
 * 如果栈是空的，返回 true。
 * @return {boolean} 栈是否为空
 */
ImplementStackUsingQueues.prototype.empty = function() {
    // 主队列为空即栈为空
    return this.q1.length === 0;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 225. 用队列实现栈 测试 ===\n');

    // 按 LeetCode 示例操作序列演示
    const myStack = new ImplementStackUsingQueues();
    myStack.push(1);
    console.log('push(1)');
    myStack.push(2);
    console.log('push(2)');
    console.log('top() 输出:', myStack.top());
    // 期望输出: 2
    console.log('pop() 输出:', myStack.pop());
    // 期望输出: 2
    console.log('empty() 输出:', myStack.empty());
    // 期望输出: false

    console.log();

    // 边界用例：连续 push 多次后依次 pop，验证 LIFO 顺序
    const stack2 = new ImplementStackUsingQueues();
    stack2.push(1);
    stack2.push(2);
    stack2.push(3);
    console.log('连续 push(1,2,3) 后 pop() 输出:', stack2.pop());
    // 期望输出: 3
    console.log('pop() 输出:', stack2.pop());
    // 期望输出: 2
    console.log('pop() 输出:', stack2.pop());
    // 期望输出: 1
    console.log('全部弹出后 empty() 输出:', stack2.empty());
    // 期望输出: true

    console.log();

    // 边界用例：top 不删除元素，多次调用结果一致
    const stack3 = new ImplementStackUsingQueues();
    stack3.push(5);
    stack3.push(6);
    console.log('push(5,6) 后 top() 输出:', stack3.top());
    // 期望输出: 6
    console.log('再次 top() 输出:', stack3.top());
    // 期望输出: 6
    console.log('top() 后 pop() 输出:', stack3.pop());
    // 期望输出: 6
})();
