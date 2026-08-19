/**
 * 有效的字母异位词
 *
 * 给定两个字符串 s 和 t，编写一个函数来判断 t 是否是 s 的字母异位词。
 * 若 s 和 t 中每个字符出现的次数都相同，则称 s 和 t 互为字母异位词。
 *
 * @example
 * 输入：s = "anagram", t = "nagaram"
 * 输出：true
 *
 * @example
 * 输入：s = "rat", t = "car"
 * 输出：false
 *
 * @param {string} s - 字符串 s
 * @param {string} t - 字符串 t
 * @return {boolean} t 是 s 的字母异位词返回 true，否则返回 false
 */
var isAnagram = function(s, t) {
    // 长度不同，不可能互为字母异位词，直接返回 false
    if (s.length !== t.length) {
        return false;
    }

    // 用长度为 26 的数组记录每个小写字母出现的次数，下标 0~25 对应 a~z（初始全为 0）
    const count = new Array(26).fill(0);

    // 遍历 s，对每个字符出现的位置计数 +1（97 是字符 'a' 的 ASCII 码）
    for (let i = 0; i < s.length; i++) {
        count[s.charCodeAt(i) - 97]++;
    }

    // 遍历 t，对每个字符出现的位置计数 -1
    for (let i = 0; i < t.length; i++) {
        count[t.charCodeAt(i) - 97]--;
    }

    // 检查数组是否全部为 0，只要有非 0 说明某个字符出现次数不同
    for (let i = 0; i < 26; i++) {
        if (count[i] !== 0) {
            return false;
        }
    }
    // 所有字符出现次数都相同，是字母异位词
    return true;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 242. 有效的字母异位词 测试 ===\n');

    // 测试用例 1
    const s1 = 'anagram';
    const t1 = 'nagaram';
    console.log('Test 1 输入: s =', s1 + ', t =', t1);
    console.log('Test 1 输出:', isAnagram(s1, t1));
    // 期望输出: true

    // 测试用例 2
    const s2 = 'rat';
    const t2 = 'car';
    console.log('Test 2 输入: s =', s2 + ', t =', t2);
    console.log('Test 2 输出:', isAnagram(s2, t2));
    // 期望输出: false

    // 测试用例 3（边界情况：两个空字符串）
    const s3 = '';
    const t3 = '';
    console.log('Test 3 输入: s =', s3 + ', t =', t3);
    console.log('Test 3 输出:', isAnagram(s3, t3));
    // 期望输出: true

    // 测试用例 4（边界情况：长度不同）
    const s4 = 'a';
    const t4 = 'ab';
    console.log('Test 4 输入: s =', s4 + ', t =', t4);
    console.log('Test 4 输出:', isAnagram(s4, t4));
    // 期望输出: false

    // 测试用例 5（边界情况：两个字符串完全相同）
    const s5 = 'abc';
    const t5 = 'abc';
    console.log('Test 5 输入: s =', s5 + ', t =', t5);
    console.log('Test 5 输出:', isAnagram(s5, t5));
    // 期望输出: true

    // 测试用例 6（边界情况：字符相同但出现次数不同）
    const s6 = 'aab';
    const t6 = 'abb';
    console.log('Test 6 输入: s =', s6 + ', t =', t6);
    console.log('Test 6 输出:', isAnagram(s6, t6));
    // 期望输出: false
})();

/**
 * // 备选思路 1：使用 Map 统计字符出现次数（适用于任意字符集）
 * var isAnagram = function(s, t) {
 *     if (s.length !== t.length) return false;
 *     const map = new Map();
 *     for (const ch of s) map.set(ch, (map.get(ch) || 0) + 1);
 *     for (const ch of t) {
 *         if (!map.has(ch) || map.get(ch) === 0) return false;
 *         map.set(ch, map.get(ch) - 1);
 *     }
 *     return true;
 * };
 *
 * // 备选思路 2：排序后比较（时间复杂度 O(n log n)）
 * var isAnagram = function(s, t) {
 *     if (s.length !== t.length) return false;
 *     return s.split('').sort().join('') === t.split('').sort().join('');
 * };
 */
