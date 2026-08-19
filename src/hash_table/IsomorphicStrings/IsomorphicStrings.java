package hash_table.IsomorphicStrings;

import java.util.*;

/**
 * 同构字符串
 * <p>
 * 给定两个字符串 s 和 t，判断它们是否是同构的。
 * 如果 s 中的字符可以按某种映射关系替换得到 t，那么这两个字符串是同构的。
 * 每个出现的字符都应当映射到另一个字符，同时不改变字符的顺序。
 * 不同字符不能映射到同一个字符上，相同字符只能映射到同一个字符上，字符可以映射到自己本身。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：s = "egg", t = "add"
 * 输出：true
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：s = "foo", t = "bar"
 * 输出：false
 * </pre>
 *
 * <b>示例 3：</b>
 * <pre>
 * 输入：s = "paper", t = "title"
 * 输出：true
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/isomorphic-strings/">LeetCode 205. 同构字符串</a>
 */
public class IsomorphicStrings {

    /**
     * 判断两个字符串是否同构。
     * <p>
     * 使用两个 HashMap 互相映射：mapST 记录 s 的字符到 t 的字符的映射，
     * mapTS 记录 t 的字符到 s 的字符的映射（防止两个不同字符映射到同一个字符）。
     * 遍历时双向校验，映射不一致则返回 false。
     * </p>
     *
     * @param s 字符串一
     * @param t 字符串二
     * @return 同构返回 true，否则返回 false
     */
    public boolean isIsomorphic(String s, String t) {
        // 备选思路：只用一个 Map 记录 s→t 的映射，再用一个 Set 记录已被映射过的 t 字符，
        // 防止多个 s 字符映射到同一个 t 字符（多对一）
        /*
          Map<Character, Character> map = new HashMap<>();
          Set<Character> used = new HashSet<>();
          for (int i = 0; i < s.length(); i++) {
              char cs = s.charAt(i);
              char ct = t.charAt(i);
              if (map.containsKey(cs)) {
                  if (map.get(cs) != ct) {
                      return false;
                  }
              } else {
                  if (used.contains(ct)) {
                      return false;
                  }
                  map.put(cs, ct);
                  used.add(ct);
              }
          }
          return true;
         */

        // 长度不同不可能同构
        if (s.length() != t.length()) {
            return false;
        }

        // 两个方向都做映射，保证一一对应
        Map<Character, Character> mapST = new HashMap<>();
        Map<Character, Character> mapTS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char cs = s.charAt(i);
            char ct = t.charAt(i);

            // 正向校验：cs 之前映射过的字符必须还是 ct
            if (mapST.containsKey(cs) && mapST.get(cs) != ct) {
                return false;
            }
            // 反向校验：ct 之前映射过的字符必须还是 cs（防止多对一）
            if (mapTS.containsKey(ct) && mapTS.get(ct) != cs) {
                return false;
            }

            // 建立双向映射
            mapST.put(cs, ct);
            mapTS.put(ct, cs);
        }

        return true;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        IsomorphicStrings solution = new IsomorphicStrings();

        // 测试用例 1
        System.out.println("Test 1 输入: s = \"egg\", t = \"add\"");
        System.out.println("Test 1 输出: " + solution.isIsomorphic("egg", "add"));
        // 期望输出: true

        // 测试用例 2
        System.out.println("Test 2 输入: s = \"foo\", t = \"bar\"");
        System.out.println("Test 2 输出: " + solution.isIsomorphic("foo", "bar"));
        // 期望输出: false

        // 测试用例 3
        System.out.println("Test 3 输入: s = \"paper\", t = \"title\"");
        System.out.println("Test 3 输出: " + solution.isIsomorphic("paper", "title"));
        // 期望输出: true

        // 测试用例 4（边界情况：两个空字符串）
        System.out.println("Test 4 输入: s = \"\", t = \"\"");
        System.out.println("Test 4 输出: " + solution.isIsomorphic("", ""));
        // 期望输出: true

        // 测试用例 5（边界情况：长度不同）
        System.out.println("Test 5 输入: s = \"ab\", t = \"abc\"");
        System.out.println("Test 5 输出: " + solution.isIsomorphic("ab", "abc"));
        // 期望输出: false
    }
}
