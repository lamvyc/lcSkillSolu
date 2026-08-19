/**
 * 有效的括号
 *
 * 给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串 s，判断字符串是否有效。
 * 有效字符串需满足：
 * 1. 左括号必须用相同类型的右括号闭合；
 * 2. 左括号必须以正确的顺序闭合；
 * 3. 每个右括号都有一个对应的相同类型的左括号。
 *
 * @example
 * 输入：s = "()"
 * 输出：true
 *
 * @example
 * 输入：s = "()[]{}"
 * 输出：true
 *
 * @example
 * 输入：s = "(]"
 * 输出：false
 *
 * @example
 * 输入：s = "([])"
 * 输出：true
 *
 * @param {string} s - 只包含括号字符的字符串
 * @return {boolean} 字符串是否有效
 */
var isValid = function(s) {
    // 哈希映射：右括号 -> 匹配的左括号
    const map = {
        ')': '(',
        ']': '[',
        '}': '{'
    };

    // 用数组模拟栈
    const stack = [];

    // 遍历字符串中的每个字符
    for (const c of s) {
        if (map[c]) {
            // 当前是右括号：先检查栈是否为空，栈空说明没有可匹配的左括号
            if (stack.length === 0) {
                return false;
            }
            // 弹出栈顶左括号并与之比对，不匹配则返回 false
            const top = stack.pop();
            if (top !== map[c]) {
                return false;
            }
        } else {
            // 当前是左括号，入栈等待匹配
            stack.push(c);
        }
    }
    // 全部匹配后栈应为空；栈非空说明存在未闭合的左括号
    return stack.length === 0;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 20. 有效的括号 测试 ===\n');

    // 测试用例 1
    const s1 = '()';
    console.log('Test 1 输入:', s1);
    console.log('Test 1 输出:', isValid(s1));
    // 期望输出: true

    // 测试用例 2
    const s2 = '()[]{}';
    console.log('Test 2 输入:', s2);
    console.log('Test 2 输出:', isValid(s2));
    // 期望输出: true

    // 测试用例 3
    const s3 = '(]';
    console.log('Test 3 输入:', s3);
    console.log('Test 3 输出:', isValid(s3));
    // 期望输出: false

    // 测试用例 4
    const s4 = '([])';
    console.log('Test 4 输入:', s4);
    console.log('Test 4 输出:', isValid(s4));
    // 期望输出: true

    // 测试用例 5（边界情况：空字符串）
    const s5 = '';
    console.log('Test 5 输入:', s5);
    console.log('Test 5 输出:', isValid(s5));
    // 期望输出: true

    // 测试用例 6（边界情况：单个左括号，未闭合）
    const s6 = '(';
    console.log('Test 6 输入:', s6);
    console.log('Test 6 输出:', isValid(s6));
    // 期望输出: false

    // 测试用例 7（边界情况：交错闭合 "([)]" 不符合正确的顺序）
    const s7 = '([)]';
    console.log('Test 7 输入:', s7);
    console.log('Test 7 输出:', isValid(s7));
    // 期望输出: false
})();
