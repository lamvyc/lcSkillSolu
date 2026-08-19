package hash_table.WordPattern;

import java.util.*;

/**
 * 单词规律
 * <p>
 * 给定一种规律 pattern 和一个字符串 s，判断 s 是否遵循相同的规律。
 * 这里的遵循指完全匹配，例如 pattern 里的每个字母和字符串 s 中的每个非空单词之间存在着双向连接的对应规律。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：pattern = "abba", s = "dog cat cat dog"
 * 输出：true
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：pattern = "abba", s = "dog cat cat fish"
 * 输出：false
 * </pre>
 *
 * <b>示例 3：</b>
 * <pre>
 * 输入：pattern = "aaaa", s = "dog cat cat dog"
 * 输出：false
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/word-pattern/">LeetCode 290. 单词规律</a>
 */
public class WordPattern {

    /**
     * 判断字符串 s 是否遵循 pattern 的规律。
     * <p>
     * 用空格把 s 拆成单词数组，长度与 pattern 不一致直接返回 false。
     * 用 Map&lt;Character, String&gt; 记录 pattern 字符到单词的映射，
     * 再用 Set&lt;String&gt; 记录已被映射过的单词，防止多个字符映射到同一个单词（多对一）。
     * </p>
     *
     * @param pattern 规律字符串
     * @param s       待判断的字符串
     * @return 遵循规律返回 true，否则返回 false
     */
    public boolean wordPattern(String pattern, String s) {
        // 按空格拆分单词；注意 Java 中 "" .split(" ") 返回 [""]，长度为 1
        String[] words = s.split(" ");

        // 单词个数与 pattern 长度不一致，一定不匹配
        if (pattern.length() != words.length) {
            return false;
        }

        // 记录 pattern 字符 -> 单词 的映射
        Map<Character, String> map = new HashMap<>();
        // 记录已经被映射过的单词，防止多个字符映射到同一个单词
        Set<String> usedWords = new HashSet<>();

        for (int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            String word = words[i];

            if (map.containsKey(ch)) {
                // 该字符之前映射的单词必须还是当前单词
                if (!map.get(ch).equals(word)) {
                    return false;
                }
            } else {
                // 该单词已被其他字符映射过，说明多对一，不匹配
                if (usedWords.contains(word)) {
                    return false;
                }
                // 建立新映射
                map.put(ch, word);
                usedWords.add(word);
            }
        }

        return true;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        WordPattern solution = new WordPattern();

        // 测试用例 1
        System.out.println("Test 1 输入: pattern = \"abba\", s = \"dog cat cat dog\"");
        System.out.println("Test 1 输出: " + solution.wordPattern("abba", "dog cat cat dog"));
        // 期望输出: true

        // 测试用例 2
        System.out.println("Test 2 输入: pattern = \"abba\", s = \"dog cat cat fish\"");
        System.out.println("Test 2 输出: " + solution.wordPattern("abba", "dog cat cat fish"));
        // 期望输出: false

        // 测试用例 3
        System.out.println("Test 3 输入: pattern = \"aaaa\", s = \"dog cat cat dog\"");
        System.out.println("Test 3 输出: " + solution.wordPattern("aaaa", "dog cat cat dog"));
        // 期望输出: false

        // 测试用例 4（边界情况：s 为空字符串，split 返回 [""]，长度与 pattern 不匹配）
        System.out.println("Test 4 输入: pattern = \"ab\", s = \"\"");
        System.out.println("Test 4 输出: " + solution.wordPattern("ab", ""));
        // 期望输出: false

        // 测试用例 5（边界情况：单个字符映射到单个单词）
        System.out.println("Test 5 输入: pattern = \"a\", s = \"dog\"");
        System.out.println("Test 5 输出: " + solution.wordPattern("a", "dog"));
        // 期望输出: true
    }
}
