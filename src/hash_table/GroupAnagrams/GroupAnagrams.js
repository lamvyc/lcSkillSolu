/**
 * 字母异位词分组
 *
 * 给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。
 * 字母异位词 是由重新排列源单词的所有字母得到的一个新单词。
 *
 * 示例 1：
 *   输入：strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
 *   输出：[["bat"],["nat","tan"],["ate","eat","tea"]]
 *
 * 示例 2：
 *   输入：strs = [""]
 *   输出：[[""]]
 *
 * 示例 3：
 *   输入：strs = ["a"]
 *   输出：[["a"]]
 *
 * @param {string[]} strs 字符串数组
 * @returns {string[][]} 分组后的字母异位词列表
 */
function groupAnagrams(strs) {
    // 哈希表：对每个字符串按字符排序，排序后的结果(唯一)作为 key，原始字符串加入对应的组 =》本质上是利用map键的唯一性
    // 字母异位词（Anagrams）的定义就是：由完全相同的字母重新排列组成的单词，既然字母种类和数量完全一样，那么不管它们原来的顺序多乱，只要按字母表排个序，最终的结果绝对是同一个字符串！
    const map = new Map();

    for (const s of strs) {
        // 'eat' => ['e', 'a', 't'] => ['a', 'e' , 't'] => 'aet'
        const key = s.split('').sort().join('');

        if (!map.has(key)) {
            map.set(key, []);
        }
        map.get(key).push(s);
    }

    return Array.from(map.values());
}

// ===== 测试入口 =====

// 测试用例 1
const strs1 = ["eat", "tea", "tan", "ate", "nat", "bat"];
console.log("Test 1:", JSON.stringify(groupAnagrams(strs1)));
// 期望输出: [["bat"],["nat","tan"],["ate","eat","tea"]]

// 测试用例 2
const strs2 = [""];
console.log("Test 2:", JSON.stringify(groupAnagrams(strs2)));
// 期望输出: [[""]]

// 测试用例 3
const strs3 = ["a"];
console.log("Test 3:", JSON.stringify(groupAnagrams(strs3)));
// 期望输出: [["a"]]