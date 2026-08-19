package string.ValidAnagram;

/**
 * 有效的字母异位词
 * <p>
 * 给定两个字符串 s 和 t，编写一个函数来判断 t 是否是 s 的字母异位词。
 * 若 s 和 t 中每个字符出现的次数都相同，则称 s 和 t 互为字母异位词。
 * 例如 s = "anagram"，t = "nagaram"，两个字符串中每个字符出现的次数都相同。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：s = "anagram", t = "nagaram"
 * 输出：true
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：s = "rat", t = "car"
 * 输出：false
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/valid-anagram/">LeetCode 242. 有效的字母异位词</a>
 */
public class ValidAnagram {

    /**
     * 判断 t 是否是 s 的字母异位词。
     * <p>
     * 使用计数法：两个字符串长度不同直接返回 false；
     * 用长度为 26 的 int 数组统计 s 中每个小写字母出现的次数（+1），
     * 再遍历 t 对对应位置递减（-1），最后检查数组是否全部为 0。
     * </p>
     *
     * @param s 字符串 s
     * @param t 字符串 t
     * @return t 是 s 的字母异位词返回 true，否则返回 false
     */
    public boolean isAnagram(String s, String t) {
        // 长度不同，不可能互为字母异位词，直接返回 false
        if (s.length() != t.length()) {
            return false;
        }

        // 用长度为 26 的数组记录每个小写字母出现的次数，下标 0~25 对应 a~z
        int[] count = new int[26];

        // 遍历 s，对每个字符出现的位置计数 +1
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        // 遍历 t，对每个字符出现的位置计数 -1
        for (int i = 0; i < t.length(); i++) {
            count[t.charAt(i) - 'a']--;
        }

        // 检查数组是否全部为 0，只要有非 0 说明某个字符出现次数不同
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        // 所有字符出现次数都相同，是字母异位词
        return true;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        ValidAnagram solution = new ValidAnagram();

        // 测试用例 1
        String s1 = "anagram";
        String t1 = "nagaram";
        System.out.println("Test 1 输入: s = \"" + s1 + "\", t = \"" + t1 + "\"");
        System.out.println("Test 1 输出: " + solution.isAnagram(s1, t1));
        // 期望输出: true

        // 测试用例 2
        String s2 = "rat";
        String t2 = "car";
        System.out.println("Test 2 输入: s = \"" + s2 + "\", t = \"" + t2 + "\"");
        System.out.println("Test 2 输出: " + solution.isAnagram(s2, t2));
        // 期望输出: false

        // 测试用例 3（边界情况：两个空字符串）
        String s3 = "";
        String t3 = "";
        System.out.println("Test 3 输入: s = \"" + s3 + "\", t = \"" + t3 + "\"");
        System.out.println("Test 3 输出: " + solution.isAnagram(s3, t3));
        // 期望输出: true

        // 测试用例 4（边界情况：长度不同）
        String s4 = "a";
        String t4 = "ab";
        System.out.println("Test 4 输入: s = \"" + s4 + "\", t = \"" + t4 + "\"");
        System.out.println("Test 4 输出: " + solution.isAnagram(s4, t4));
        // 期望输出: false

        // 测试用例 5（边界情况：两个字符串完全相同）
        String s5 = "abc";
        String t5 = "abc";
        System.out.println("Test 5 输入: s = \"" + s5 + "\", t = \"" + t5 + "\"");
        System.out.println("Test 5 输出: " + solution.isAnagram(s5, t5));
        // 期望输出: true

        // 测试用例 6（边界情况：字符相同但出现次数不同）
        String s6 = "aab";
        String t6 = "abb";
        System.out.println("Test 6 输入: s = \"" + s6 + "\", t = \"" + t6 + "\"");
        System.out.println("Test 6 输出: " + solution.isAnagram(s6, t6));
        // 期望输出: false
    }
}

/*
 * 知识点：
 * - 计数法：用固定长度的数组统计字符出现次数，时间复杂度 O(n)，空间复杂度 O(1)
 * - 字符与下标转换：s.charAt(i) - 'a' 把小写字母映射到 0~25
 *
 * 备选思路：排序后比较两个字符串的字符数组是否相等。
 * public boolean isAnagram(String s, String t) {
 *     if (s.length() != t.length()) {
 *         return false;
 *     }
 *     // 将两个字符串转为字符数组并排序
 *     char[] sArr = s.toCharArray();
 *     char[] tArr = t.toCharArray();
 *     Arrays.sort(sArr);
 *     Arrays.sort(tArr);
 *     // 排序后数组相等说明互为字母异位词（时间复杂度 O(n log n)）
 *     return Arrays.equals(sArr, tArr);
 * }
 */
