/**
 * 快乐数
 *
 * 编写一个算法来判断一个数 n 是不是快乐数。
 * 快乐数定义为：对于一个正整数，每一次将该数替换为它每个位置上的数字的平方和，
 * 然后重复这个过程直到这个数变为 1，也可能是无限循环但始终变不到 1。
 * 如果可以变为 1，那么这个数就是快乐数。
 *
 * 示例 1：
 *   输入：n = 19
 *   输出：true
 *   解释：1²+9²=82 → 8²+2²=68 → 6²+8²=100 → 1²+0²+0²=1
 *
 * 示例 2：
 *   输入：n = 2
 *   输出：false
 *
 * @param {number} n 正整数
 * @returns {boolean} 是快乐数返回 true，否则返回 false
 */
var isHappy = function(n) {
    // Set 记录出现过的数，用于检测循环
    const seen = new Set();

    // 循环直到结果为 1 或出现重复的数
    while (n !== 1 && !seen.has(n)) {
        // 记录当前数
        seen.add(n);
        // 计算各位数字的平方和，作为下一轮的数
        n = getNext(n);
    }

    // 退出循环说明 n === 1（快乐数）或出现循环（不是快乐数）
    return n === 1;
};

/**
 * 计算一个数各位数字的平方和
 *
 * @param {number} n 当前数
 * @returns {number} 各位数字的平方和
 */
function getNext(n) {
    let sum = 0;
    while (n > 0) {
        // 取最低位数字
        const digit = n % 10;
        // 累加该位的平方
        sum += digit * digit;
        // 去掉最低位
        n = Math.floor(n / 10);
    }
    return sum;
}

/**
 * 测试入口
 */
(function test() {
    console.log('=== 202. 快乐数 测试 ===\n');

    // 测试用例 1
    console.log('Test 1 输入: n = 19');
    console.log('Test 1 输出:', isHappy(19));
    // 期望输出: true

    // 测试用例 2
    console.log('Test 2 输入: n = 2');
    console.log('Test 2 输出:', isHappy(2));
    // 期望输出: false

    // 测试用例 3（边界情况：n = 1）
    console.log('Test 3 输入: n = 1');
    console.log('Test 3 输出:', isHappy(1));
    // 期望输出: true

    // 测试用例 4（边界情况：n = 7，也是快乐数）
    console.log('Test 4 输入: n = 7');
    console.log('Test 4 输出:', isHappy(7));
    // 期望输出: true

    // 测试用例 5（非快乐数示例）
    console.log('Test 5 输入: n = 3');
    console.log('Test 5 输出:', isHappy(3));
    // 期望输出: false
})();
