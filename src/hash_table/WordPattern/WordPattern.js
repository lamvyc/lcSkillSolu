/**
 * 单词规律
 *
 * 给定一种规律 pattern 和一个字符串 s，判断 s 是否遵循相同的规律。
 * 这里的遵循指完全匹配，例如 pattern 里的每个字母和字符串 s 中的每个非空单词之间存在着双向连接的对应规律。
 *
 * 示例 1：
 *   输入：pattern = "abba", s = "dog cat cat dog"
 *   输出：true
 *
 * 示例 2：
 *   输入：pattern = "abba", s = "dog cat cat fish"
 *   输出：false
 *
 * 示例 3：
 *   输入：pattern = "aaaa", s = "dog cat cat dog"
 *   输出：false
 *
 * @param {string} pattern 规律字符串
 * @param {string} s 待判断的字符串
 * @returns {boolean} 遵循规律返回 true，否则返回 false
 */
var wordPattern = function(pattern, s) {
    // 按空格拆分单词
    const words = s.split(' ');

    // 单词个数与 pattern 长度不一致，一定不匹配
    if (pattern.length !== words.length) {
        return false;
    }

    // 记录 pattern 字符 -> 单词 的映射
    const map = new Map();
    // 记录已经被映射过的单词，防止多个字符映射到同一个单词（多对一）
    const usedWords = new Set();

    for (let i = 0; i < pattern.length; i++) {
        const ch = pattern[i];
        const word = words[i];

        if (map.has(ch)) {
            // 该字符之前映射的单词必须还是当前单词
            if (map.get(ch) !== word) {
                return false;
            }
        } else {
            // 该单词已被其他字符映射过，说明多对一，不匹配
            if (usedWords.has(word)) {
                return false;
            }
            // 建立新映射
            map.set(ch, word);
            usedWords.add(word);
        }
    }

    return true;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 290. 单词规律 测试 ===\n');

    // 测试用例 1
    console.log('Test 1 输入: pattern = "abba", s = "dog cat cat dog"');
    console.log('Test 1 输出:', wordPattern('abba', 'dog cat cat dog'));
    // 期望输出: true

    // 测试用例 2
    console.log('Test 2 输入: pattern = "abba", s = "dog cat cat fish"');
    console.log('Test 2 输出:', wordPattern('abba', 'dog cat cat fish'));
    // 期望输出: false

    // 测试用例 3
    console.log('Test 3 输入: pattern = "aaaa", s = "dog cat cat dog"');
    console.log('Test 3 输出:', wordPattern('aaaa', 'dog cat cat dog'));
    // 期望输出: false

    // 测试用例 4（边界情况：s 为空字符串，split 返回 [""]，长度与 pattern 不匹配）
    console.log('Test 4 输入: pattern = "ab", s = ""');
    console.log('Test 4 输出:', wordPattern('ab', ''));
    // 期望输出: false

    // 测试用例 5（边界情况：单个字符映射到单个单词）
    console.log('Test 5 输入: pattern = "a", s = "dog"');
    console.log('Test 5 输出:', wordPattern('a', 'dog'));
    // 期望输出: true
})();
