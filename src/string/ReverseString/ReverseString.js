/**
 * 反转字符串
 *
 * 编写一个函数，其作用是将输入的字符串反转过来。输入字符串以字符数组 char[] 的形式给出。
 * 不要给另外的数组分配额外的空间，你必须原地修改输入数组、使用 O(1) 的额外空间解决这一问题。
 *
 * @example
 * 输入：s = ["h","e","l","l","o"]
 * 输出：["o","l","l","e","h"]
 *
 * @example
 * 输入：s = ["H","a","n","n","a","h"]
 * 输出：["h","a","n","n","a","H"]
 *
 * @param {character[]} s - 需要反转的字符数组
 * @return {void} 不要返回任何东西，而是原地修改输入数组
 */
var reverseString = function(s) {
    // 双指针初始化：left 指向数组第一个元素，right 指向数组最后一个元素
    let left = 0;
    let right = s.length - 1;

    // 当 left < right 时，持续交换
    while (left < right) {
        // 交换 s[left] 和 s[right]
        // 使用 ES6 解构赋值进行交换
        [s[left], s[right]] = [s[right], s[left]];

        // 指针向中间移动
        left++;
        right--;
    }
    // 当 left >= right 时，整个数组已反转完成
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 344. 反转字符串 测试 ===\n');

    // 测试用例 1
    const s1 = ['h', 'e', 'l', 'l', 'o'];
    console.log('Test 1 输入:', s1);
    reverseString(s1);
    console.log('Test 1 输出:', s1);
    // 期望输出: ['o', 'l', 'l', 'e', 'h']

    // 测试用例 2
    const s2 = ['H', 'a', 'n', 'n', 'a', 'h'];
    console.log('Test 2 输入:', s2);
    reverseString(s2);
    console.log('Test 2 输出:', s2);
    // 期望输出: ['h', 'a', 'n', 'n', 'a', 'H']

    // 测试用例 3（边界情况：空数组）
    const s3 = [];
    console.log('Test 3 输入:', s3);
    reverseString(s3);
    console.log('Test 3 输出:', s3);
    // 期望输出: []

    // 测试用例 4（边界情况：单字符）
    const s4 = ['a'];
    console.log('Test 4 输入:', s4);
    reverseString(s4);
    console.log('Test 4 输出:', s4);
    // 期望输出: ['a']

    // 测试用例 5（边界情况：偶数长度）
    const s5 = ['1', '2', '3', '4'];
    console.log('Test 5 输入:', s5);
    reverseString(s5);
    console.log('Test 5 输出:', s5);
    // 期望输出: ['4', '3', '2', '1']
})();


/**
 * // 方式 1：双指针 + while 循环（推荐）
 * var reverseString = function(s) {
 *     let l = 0, r = s.length - 1;
 *     while (l < r) {
 *         [s[l], s[r]] = [s[r], s[l]];
 *         l++;
 *         r--;
 *     }
 * };
 *
 * // 方式 2：双指针 + for 循环
 * var reverseString = function(s) {
 *     for (let l = 0, r = s.length - 1; l < r; l++, r--) {
 *         [s[l], s[r]] = [s[r], s[l]];
 *     }
 * };
 *
 * // 方式 3：递归（不推荐，因为不是 O(1) 空间）
 * var reverseString = function(s, l = 0, r = s.length - 1) {
 *     if (l >= r) return;
 *     [s[l], s[r]] = [s[r], s[l]];
 *     reverseString(s, l + 1, r - 1);
 * };
 * */