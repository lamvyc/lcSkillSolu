/**
 * 验证回文串
 *
 * 如果在将所有大写字符转换为小写字符、并移除所有非字母数字字符之后，
 * 短语正着读和反着读都一样，则可以认为该短语是一个回文串。
 * 字母和数字都属于字母数字字符。给你一个字符串 s，如果是回文串返回 true，否则返回 false。
 *
 * @example
 * 输入：s = "A man, a plan, a canal: Panama"
 * 输出：true
 *
 * @example
 * 输入：s = "race a car"
 * 输出：false
 *
 * @example
 * 输入：s = " "
 * 输出：true
 *
 * @param {string} s - 待判断的字符串
 * @return {boolean} 如果是回文串返回 true，否则返回 false
 */
var isPalindrome = function(s) {
    // 双指针初始化：left 指向字符串头部，right 指向字符串尾部
    let left = 0;
    let right = s.length - 1;

    // 当 left < right 时，持续向中间扫描
    while (left < right) {
        // 跳过左侧所有非字母数字字符
        while (left < right && !isAlphanumeric(s[left])) {
            left++;
        }
        // 跳过右侧所有非字母数字字符
        while (left < right && !isAlphanumeric(s[right])) {
            right--;
        }

        // 将两侧字符统一转为小写后比较，不相等则不是回文串
        if (s[left].toLowerCase() !== s[right].toLowerCase()) {
            return false;
        }

        // 指针向中间移动
        left++;
        right--;
    }
    // 所有对应字符都相等，是回文串
    return true;
};

/**
 * 判断字符是否为字母或数字
 *
 * @param {string} ch - 单个字符
 * @return {boolean} 是字母或数字返回 true，否则返回 false
 */
var isAlphanumeric = function(ch) {
    // 方式 1：正则判断（简洁直观）
    return /[a-zA-Z0-9]/.test(ch);

    // 方式 2：charCode 判断（避免正则开销）
    // const code = ch.charCodeAt(0);
    // return (code >= 48 && code <= 57)      // 数字 0-9
    //     || (code >= 65 && code <= 90)      // 大写字母 A-Z
    //     || (code >= 97 && code <= 122);    // 小写字母 a-z
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 125. 验证回文串 测试 ===\n');

    // 测试用例 1
    const s1 = 'A man, a plan, a canal: Panama';
    console.log('Test 1 输入:', s1);
    console.log('Test 1 输出:', isPalindrome(s1));
    // 期望输出: true

    // 测试用例 2
    const s2 = 'race a car';
    console.log('Test 2 输入:', s2);
    console.log('Test 2 输出:', isPalindrome(s2));
    // 期望输出: false

    // 测试用例 3（边界情况：全部为非字母数字字符，移除非字母数字后为空串 ""）
    const s3 = ' ';
    console.log('Test 3 输入:', s3);
    console.log('Test 3 输出:', isPalindrome(s3));
    // 期望输出: true

    // 测试用例 4（边界情况：空串）
    const s4 = '';
    console.log('Test 4 输入:', s4);
    console.log('Test 4 输出:', isPalindrome(s4));
    // 期望输出: true

    // 测试用例 5（边界情况：数字与字母不相等，0P 不是回文）
    const s5 = '0P';
    console.log('Test 5 输入:', s5);
    console.log('Test 5 输出:', isPalindrome(s5));
    // 期望输出: false

    // 测试用例 6（边界情况：下划线等符号被忽略）
    const s6 = 'ab_a';
    console.log('Test 6 输入:', s6);
    console.log('Test 6 输出:', isPalindrome(s6));
    // 期望输出: true
})();

/**
 * // 备选思路：先过滤成纯小写字母数字串，再反转比较。
 * var isPalindrome = function(s) {
 *     // 用正则过滤掉所有非字母数字字符，并统一转为小写
 *     const filtered = s.toLowerCase().replace(/[^a-z0-9]/g, '');
 *     // 反转后与原串比较是否相等
 *     return filtered === filtered.split('').reverse().join('');
 * };
 */
