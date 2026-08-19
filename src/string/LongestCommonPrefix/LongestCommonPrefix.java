package string.LongestCommonPrefix;

import java.util.*;

/**
 * 最长公共前缀
 * <p>
 * 编写一个函数来查找字符串数组中的最长公共前缀。如果不存在公共前缀，返回空字符串 ""。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：strs = ["flower","flow","flight"]
 * 输出："fl"
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：strs = ["dog","racecar","car"]
 * 输出：""
 * 解释：输入不存在公共前缀
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/longest-common-prefix/">LeetCode 14. 最长公共前缀</a>
 */
public class LongestCommonPrefix {

    /**
     * 查找字符串数组中的最长公共前缀。
     * <p>
     * 使用纵向扫描法：以第一个字符串为基准，逐列比较所有字符串同一位置的字符，
     * 一旦某个字符串越界或字符不相等，就返回已经匹配的前缀；
     * 若所有字符串都与基准字符串完全一致，则基准字符串本身就是最长公共前缀。
     * </p>
     *
     * @param strs 字符串数组
     * @return 最长公共前缀，不存在时返回空字符串 ""
     */
    public String longestCommonPrefix(String[] strs) {
        // 空数组直接返回空字符串
        if (strs == null || strs.length == 0) {
            return "";
        }

        // 以第一个字符串为基准，逐列扫描
        for (int i = 0; i < strs[0].length(); i++) {
            // 取出基准字符串第 i 列的字符
            char c = strs[0].charAt(i);

            // 与其余所有字符串的第 i 列字符逐一比较
            for (int j = 1; j < strs.length; j++) {
                // 某个字符串越界，或字符不相等，说明公共前缀到此结束
                if (i >= strs[j].length() || strs[j].charAt(i) != c) {
                    // 返回已匹配的前缀（基准字符串的前 i 个字符）
                    return strs[0].substring(0, i);
                }
            }
        }
        // 所有列都比较完仍未返回，基准字符串本身就是最长公共前缀
        return strs[0];
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        LongestCommonPrefix solution = new LongestCommonPrefix();

        // 测试用例 1
        String[] strs1 = {"flower", "flow", "flight"};
        System.out.println("Test 1 输入: " + Arrays.toString(strs1));
        System.out.println("Test 1 输出: \"" + solution.longestCommonPrefix(strs1) + "\"");
        // 期望输出: "fl"

        // 测试用例 2
        String[] strs2 = {"dog", "racecar", "car"};
        System.out.println("Test 2 输入: " + Arrays.toString(strs2));
        System.out.println("Test 2 输出: \"" + solution.longestCommonPrefix(strs2) + "\"");
        // 期望输出: ""

        // 测试用例 3（边界情况：数组为空）
        String[] strs3 = {};
        System.out.println("Test 3 输入: " + Arrays.toString(strs3));
        System.out.println("Test 3 输出: \"" + solution.longestCommonPrefix(strs3) + "\"");
        // 期望输出: ""

        // 测试用例 4（边界情况：只有一个空字符串）
        String[] strs4 = {""};
        System.out.println("Test 4 输入: " + Arrays.toString(strs4));
        System.out.println("Test 4 输出: \"" + solution.longestCommonPrefix(strs4) + "\"");
        // 期望输出: ""

        // 测试用例 5（边界情况：只有一个字符串）
        String[] strs5 = {"a"};
        System.out.println("Test 5 输入: " + Arrays.toString(strs5));
        System.out.println("Test 5 输出: \"" + solution.longestCommonPrefix(strs5) + "\"");
        // 期望输出: "a"

        // 测试用例 6（边界情况：第一个字符串较短，其余字符串都以它为前缀）
        String[] strs6 = {"ab", "abc", "abd"};
        System.out.println("Test 6 输入: " + Arrays.toString(strs6));
        System.out.println("Test 6 输出: \"" + solution.longestCommonPrefix(strs6) + "\"");
        // 期望输出: "ab"
    }
}

/*
 * 知识点：
 * - String.substring(beginIndex)：从指定位置截取到字符串末尾
 * - String.charAt(index)：获取指定位置的字符
 * - 纵向扫描的时间复杂度 O(m * n)，m 为字符串平均长度，n 为字符串个数
 *
 * 备选思路：横向扫描——两两比较，不断取公共前缀并缩短。
 * public String longestCommonPrefix(String[] strs) {
 *     if (strs == null || strs.length == 0) {
 *         return "";
 *     }
 *     // 初始公共前缀为第一个字符串
 *     String prefix = strs[0];
 *     // 与后续每个字符串两两取公共前缀
 *     for (int i = 1; i < strs.length; i++) {
 *         // 只要当前前缀不是 strs[i] 的前缀，就不断去掉最后一个字符
 *         while (strs[i].indexOf(prefix) != 0) {
 *             prefix = prefix.substring(0, prefix.length() - 1);
 *             // 前缀被缩短为空时，说明不存在公共前缀
 *             if (prefix.isEmpty()) {
 *                 return "";
 *             }
 *         }
 *     }
 *     return prefix;
 * }
 */
