package hash_table.GroupAnagrams;

import java.util.*;

/**
 * 字母异位词分组
 * <p>
 * 给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。
 * 字母异位词 是由重新排列源单词的所有字母得到的一个新单词。
 * </p>
 */
class GroupAnagrams {

    /**
     * 将字母异位词分组。
     * <p>
     * <b>示例 1：</b>
     * <pre>
     * 输入：strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
     * 输出：[["bat"],["nat","tan"],["ate","eat","tea"]]
     * </pre>
     *
     * <b>示例 2：</b>
     * <pre>
     * 输入：strs = [""]
     * 输出：[[""]]
     * </pre>
     *
     * <b>示例 3：</b>
     * <pre>
     * 输入：strs = ["a"]
     * 输出：[["a"]]
     * </pre>
     *
     * @param strs 字符串数组
     * @return 分组后的字母异位词列表
     */
    public List<List<String>> groupAnagrams(String[] strs) {
        // 哈希表：对每个字符串按字符排序，排序后的结果作为 key，原始字符串加入对应的组
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] chars = s.toCharArray();
            // s='eat' 时 chars = ['e', 'a', 't']
            Arrays.sort(chars);
            // {'a', 'e', 't'}
            String key = new String(chars);
            /* 把字符数组 chars 转成一个新的字符串对象
               注意：chars.toString() 返回的不是 "aet"，而是类似 "[C@15db9742" 这样的内存地址字符串。
            */


            /*
            * map.computeIfAbsent(key, 函数)
            * 有 key 就返回 value，没有 key 就执行函数生成新 value 并放进去
            * */

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
            //  ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
            //  这整个返回的是一个 List<String>

            // 等价写法 ↓↓↓
            /*
             * List<String> list = map.get(key);
             *             if (list == null) {
             *                 list = new ArrayList<>();
             *                 map.put(key, list);
             *             }
             *             list.add(s);
             * */

        }

        return new ArrayList<>(map.values());
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        GroupAnagrams s = new GroupAnagrams();

        // 测试用例 1
        String[] strs1 = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println("Test 1: " + s.groupAnagrams(strs1));
        // 期望输出: [["bat"],["nat","tan"],["ate","eat","tea"]]

        // 测试用例 2
        String[] strs2 = {""};
        System.out.println("Test 2: " + s.groupAnagrams(strs2));
        // 期望输出: [[""]]

        // 测试用例 3
        String[] strs3 = {"a"};
        System.out.println("Test 3: " + s.groupAnagrams(strs3));
        // 期望输出: [["a"]]
    }
}