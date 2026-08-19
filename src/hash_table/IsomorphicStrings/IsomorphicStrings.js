/**
 * 同构字符串
 *
 * 给定两个字符串 s 和 t，判断它们是否是同构的。
 * 如果 s 中的字符可以按某种映射关系替换得到 t，那么这两个字符串是同构的。
 * 每个出现的字符都应当映射到另一个字符，同时不改变字符的顺序。
 * 不同字符不能映射到同一个字符上，相同字符只能映射到同一个字符上，字符可以映射到自己本身。
 *
 * 示例 1：
 *   输入：s = "egg", t = "add"
 *   输出：true
 *
 * 示例 2：
 *   输入：s = "foo", t = "bar"
 *   输出：false
 *
 * 示例 3：
 *   输入：s = "paper", t = "title"
 *   输出：true
 *
 * @param {string} s 字符串一
 * @param {string} t 字符串二
 * @returns {boolean} 同构返回 true，否则返回 false
 */
var isIsomorphic = function(s, t) {
    // 长度不同不可能同构
    if (s.length !== t.length) {
        return false;
    }

    // 两个方向都做映射，保证一一对应
    const mapST = new Map();
    const mapTS = new Map();

    for (let i = 0; i < s.length; i++) {
        const cs = s[i];
        const ct = t[i];

        // 正向校验：cs 之前映射过的字符必须还是 ct
        if (mapST.has(cs) && mapST.get(cs) !== ct) {
            return false;
        }
        // 反向校验：ct 之前映射过的字符必须还是 cs（防止多对一）
        if (mapTS.has(ct) && mapTS.get(ct) !== cs) {
            return false;
        }

        // 建立双向映射
        mapST.set(cs, ct);
        mapTS.set(ct, cs);
    }

    return true;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 205. 同构字符串 测试 ===\n');

    // 测试用例 1
    console.log('Test 1 输入: s = "egg", t = "add"');
    console.log('Test 1 输出:', isIsomorphic('egg', 'add'));
    // 期望输出: true

    // 测试用例 2
    console.log('Test 2 输入: s = "foo", t = "bar"');
    console.log('Test 2 输出:', isIsomorphic('foo', 'bar'));
    // 期望输出: false

    // 测试用例 3
    console.log('Test 3 输入: s = "paper", t = "title"');
    console.log('Test 3 输出:', isIsomorphic('paper', 'title'));
    // 期望输出: true

    // 测试用例 4（边界情况：两个空字符串）
    console.log('Test 4 输入: s = "", t = ""');
    console.log('Test 4 输出:', isIsomorphic('', ''));
    // 期望输出: true

    // 测试用例 5（边界情况：长度不同）
    console.log('Test 5 输入: s = "ab", t = "abc"');
    console.log('Test 5 输出:', isIsomorphic('ab', 'abc'));
    // 期望输出: false
})();
