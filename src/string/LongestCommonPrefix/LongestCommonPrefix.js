/**
 * 最长公共前缀
 *
 * 编写一个函数来查找字符串数组中的最长公共前缀。如果不存在公共前缀，返回空字符串 ""。
 *
 * @example
 * 输入：strs = ["flower","flow","flight"]
 * 输出："fl"
 *
 * @example
 * 输入：strs = ["dog","racecar","car"]
 * 输出：""
 *
 * @param {string[]} strs - 字符串数组
 * @return {string} 最长公共前缀，不存在时返回空字符串 ""
 */
var longestCommonPrefix = function(strs) {
    // 空数组直接返回空字符串
    if (strs.length === 0) {
        return "";
    }

    // 以第一个字符串为基准，逐列扫描
    for (let i = 0; i < strs[0].length; i++) {
        // 取出基准字符串第 i 列的字符
        const c = strs[0][i];

        // 与其余所有字符串的第 i 列字符逐一比较
        for (let j = 1; j < strs.length; j++) {
            // 某个字符串越界，或字符不相等，说明公共前缀到此结束
            if (i >= strs[j].length || strs[j][i] !== c) {
                // 返回已匹配的前缀（基准字符串的前 i 个字符）
                return strs[0].substring(0, i);
            }
        }
    }
    // 所有列都比较完仍未返回，基准字符串本身就是最长公共前缀
    return strs[0];
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 14. 最长公共前缀 测试 ===\n');

    // 测试用例 1
    const strs1 = ['flower', 'flow', 'flight'];
    console.log('Test 1 输入:', strs1);
    console.log('Test 1 输出:', JSON.stringify(longestCommonPrefix(strs1)));
    // 期望输出: "fl"

    // 测试用例 2
    const strs2 = ['dog', 'racecar', 'car'];
    console.log('Test 2 输入:', strs2);
    console.log('Test 2 输出:', JSON.stringify(longestCommonPrefix(strs2)));
    // 期望输出: ""

    // 测试用例 3（边界情况：数组为空）
    const strs3 = [];
    console.log('Test 3 输入:', strs3);
    console.log('Test 3 输出:', JSON.stringify(longestCommonPrefix(strs3)));
    // 期望输出: ""

    // 测试用例 4（边界情况：只有一个空字符串）
    const strs4 = [''];
    console.log('Test 4 输入:', strs4);
    console.log('Test 4 输出:', JSON.stringify(longestCommonPrefix(strs4)));
    // 期望输出: ""

    // 测试用例 5（边界情况：只有一个字符串）
    const strs5 = ['a'];
    console.log('Test 5 输入:', strs5);
    console.log('Test 5 输出:', JSON.stringify(longestCommonPrefix(strs5)));
    // 期望输出: "a"

    // 测试用例 6（边界情况：第一个字符串较短，其余字符串都以它为前缀）
    const strs6 = ['ab', 'abc', 'abd'];
    console.log('Test 6 输入:', strs6);
    console.log('Test 6 输出:', JSON.stringify(longestCommonPrefix(strs6)));
    // 期望输出: "ab"
})();

/**
 * // 备选思路：横向扫描——两两比较，不断取公共前缀并缩短。
 * var longestCommonPrefix = function(strs) {
 *     if (strs.length === 0) return "";
 *     // 初始公共前缀为第一个字符串
 *     let prefix = strs[0];
 *     // 与后续每个字符串两两取公共前缀
 *     for (let i = 1; i < strs.length; i++) {
 *         // 只要当前前缀不是 strs[i] 的前缀，就不断去掉最后一个字符
 *         while (strs[i].indexOf(prefix) !== 0) {
 *             prefix = prefix.substring(0, prefix.length - 1);
 *             // 前缀被缩短为空时，说明不存在公共前缀
 *             if (prefix === "") return "";
 *         }
 *     }
 *     return prefix;
 * };
 */
