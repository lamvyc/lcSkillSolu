/**
 * 每日温度
 *
 * 给定一个整数数组 temperatures，表示每天的温度，返回一个数组 answer，
 * 其中 answer[i] 是指对于第 i 天，下一个更高温度出现在几天后。
 * 如果气温在这之后都不会升高，请在该位置用 0 来代替。
 *
 * @example
 * 输入：temperatures = [73,74,75,71,69,72,76,73]
 * 输出：[1,1,4,2,1,1,0,0]
 *
 * @example
 * 输入：temperatures = [30,40,50,60]
 * 输出：[1,1,1,0]
 *
 * @example
 * 输入：temperatures = [30,60,90]
 * 输出：[1,1,0]
 *
 * @param {number[]} temperatures - 每天的温度数组
 * @return {number[]} answer 数组，answer[i] 表示第 i 天等待更高温度的天数
 */
var dailyTemperatures = function(temperatures) {
    const n = temperatures.length;
    // 结果数组，默认全 0（后面没有更高温度的天保持 0）
    const answer = new Array(n).fill(0);
    // 单调递减栈：存下标，栈底到栈顶对应的温度单调递减
    const stack = [];

    // 从左到右遍历每一天
    for (let i = 0; i < n; i++) {
        // 当前温度比栈顶下标对应的温度更高时，栈顶那天的答案就是今天
        while (stack.length > 0 && temperatures[stack[stack.length - 1]] < temperatures[i]) {
            const prev = stack.pop();
            // 天数差：今天 - 那天的下标
            answer[prev] = i - prev;
        }
        // 栈为空或栈顶温度不低于当前温度时，把当前下标入栈
        stack.push(i);
    }
    // 遍历结束后栈中剩余的下标找不到更高的温度，answer 保持 0
    return answer;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 739. 每日温度 测试 ===\n');

    // 测试用例 1
    const t1 = [73, 74, 75, 71, 69, 72, 76, 73];
    console.log('Test 1 输入:', t1);
    console.log('Test 1 输出:', dailyTemperatures(t1));
    // 期望输出: [1, 1, 4, 2, 1, 1, 0, 0]

    // 测试用例 2
    const t2 = [30, 40, 50, 60];
    console.log('Test 2 输入:', t2);
    console.log('Test 2 输出:', dailyTemperatures(t2));
    // 期望输出: [1, 1, 1, 0]

    // 测试用例 3
    const t3 = [30, 60, 90];
    console.log('Test 3 输入:', t3);
    console.log('Test 3 输出:', dailyTemperatures(t3));
    // 期望输出: [1, 1, 0]

    // 测试用例 4（边界情况：温度单调递减，永远等不到更高温度）
    const t4 = [90, 80, 70, 60];
    console.log('Test 4 输入:', t4);
    console.log('Test 4 输出:', dailyTemperatures(t4));
    // 期望输出: [0, 0, 0, 0]

    // 测试用例 5（边界情况：只有一天）
    const t5 = [50];
    console.log('Test 5 输入:', t5);
    console.log('Test 5 输出:', dailyTemperatures(t5));
    // 期望输出: [0]
})();
