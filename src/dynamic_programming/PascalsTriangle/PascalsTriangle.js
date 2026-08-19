/**
 * 杨辉三角
 *
 * 给定一个非负整数 numRows，生成杨辉三角的前 numRows 行。
 * 在杨辉三角中，每个数是它左上方和右上方的数的和。
 *
 * @example
 * 输入：numRows = 5
 * 输出：[[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
 *
 * @example
 * 输入：numRows = 1
 * 输出：[[1]]
 *
 * @param {number} numRows - 需要生成的行数（非负整数）
 * @return {number[][]} 杨辉三角前 numRows 行构成的二维数组
 */
var generate = function(numRows) {
    // 结果数组，存放每一行
    const result = [];

    // 逐行生成，第 i 行有 i + 1 个元素（i 从 0 开始）
    for (let i = 0; i < numRows; i++) {
        // 当前行
        const row = [];
        for (let j = 0; j <= i; j++) {
            // 每行第一个（j === 0）和最后一个（j === i）元素为 1
            if (j === 0 || j === i) {
                row.push(1);
            } else {
                // 中间元素 = 上一行相邻两数之和
                const prev = result[i - 1];
                row.push(prev[j - 1] + prev[j]);
            }
        }
        // 将当前行加入结果
        result.push(row);
    }
    return result;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 118. 杨辉三角 测试 ===\n');

    // 测试用例 1（5 行）
    console.log('Test 1 输入: numRows = 5');
    console.log('Test 1 输出:', generate(5));
    // 期望输出: [[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]

    // 测试用例 2（1 行）
    console.log('Test 2 输入: numRows = 1');
    console.log('Test 2 输出:', generate(1));
    // 期望输出: [[1]]

    // 测试用例 3（边界情况：0 行，返回空数组）
    console.log('Test 3 输入: numRows = 0');
    console.log('Test 3 输出:', generate(0));
    // 期望输出: []

    // 测试用例 4（2 行）
    console.log('Test 4 输入: numRows = 2');
    console.log('Test 4 输出:', generate(2));
    // 期望输出: [[1], [1, 1]]
})();


/**
 * // 方式 2：每行先填充 1，再从倒数第二个元素往前更新
 * // 中间元素 = 上一行相邻两数之和，从后往前更新可复用同一行数组
 * var generate = function(numRows) {
 *     const result = [];
 *     for (let i = 0; i < numRows; i++) {
 *         // 新建一行，全部初始化为 1
 *         const row = new Array(i + 1).fill(1);
 *         // 从后往前更新中间元素（跳过首尾的 1）
 *         for (let j = i - 1; j > 0; j--) {
 *             row[j] = result[i - 1][j - 1] + result[i - 1][j];
 *         }
 *         result.push(row);
 *     }
 *     return result;
 * };
 * */
