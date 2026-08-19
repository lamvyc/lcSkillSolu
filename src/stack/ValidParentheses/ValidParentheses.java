package stack.ValidParentheses;

import java.util.*;

/**
 * 有效的括号
 * <p>
 * 给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串 s，判断字符串是否有效。
 * 有效字符串需满足：
 * 1. 左括号必须用相同类型的右括号闭合；
 * 2. 左括号必须以正确的顺序闭合；
 * 3. 每个右括号都有一个对应的相同类型的左括号。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：s = "()"
 * 输出：true
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：s = "()[]{}"
 * 输出：true
 * </pre>
 *
 * <b>示例 3：</b>
 * <pre>
 * 输入：s = "(]"
 * 输出：false
 * </pre>
 *
 * <b>示例 4：</b>
 * <pre>
 * 输入：s = "([])"
 * 输出：true
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/valid-parentheses/">LeetCode 20. 有效的括号</a>
 */
public class ValidParentheses {

    /**
     * 判断字符串是否为有效的括号。
     * <p>
     * 使用栈 + 哈希映射（右括号 → 匹配的左括号）：遍历字符串，
     * 遇到左括号入栈；遇到右括号时弹出栈顶元素进行比对，
     * 若栈为空（没有可匹配的左括号）或栈顶不是匹配的左括号则返回 false；
     * 遍历结束后栈为空才说明所有括号都已正确闭合。
     * 这里用 Deque 接口（ArrayDeque 实现）模拟栈，而不是遗留类 Stack：
     * Deque 是接口、更现代且性能更好，Stack 继承自 Vector 是遗留类。
     * </p>
     *
     * @param s 只包含括号字符的字符串
     * @return 字符串是否有效
     */
    public boolean isValid(String s) {
        // 哈希映射：右括号 -> 匹配的左括号
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put(']', '[');
        map.put('}', '{');

        // 用 Deque 模拟栈（ArrayDeque 实现，性能优于遗留类 Stack）
        Deque<Character> stack = new ArrayDeque<>();

        // 遍历字符串中的每个字符
        for (char c : s.toCharArray()) {
            if (map.containsKey(c)) {
                // 当前是右括号：先检查栈是否为空，栈空说明没有可匹配的左括号
                if (stack.isEmpty()) {
                    return false;
                }
                // 弹出栈顶左括号并与之比对，不匹配则返回 false
                char top = stack.pop();
                if (top != map.get(c)) {
                    return false;
                }
            } else {
                // 当前是左括号，入栈等待匹配
                stack.push(c);
            }
        }
        // 全部匹配后栈应为空；栈非空说明存在未闭合的左括号
        return stack.isEmpty();
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        ValidParentheses solution = new ValidParentheses();

        // 测试用例 1
        String s1 = "()";
        System.out.println("Test 1 输入: " + s1);
        System.out.println("Test 1 输出: " + solution.isValid(s1));
        // 期望输出: true

        // 测试用例 2
        String s2 = "()[]{}";
        System.out.println("Test 2 输入: " + s2);
        System.out.println("Test 2 输出: " + solution.isValid(s2));
        // 期望输出: true

        // 测试用例 3
        String s3 = "(]";
        System.out.println("Test 3 输入: " + s3);
        System.out.println("Test 3 输出: " + solution.isValid(s3));
        // 期望输出: false

        // 测试用例 4
        String s4 = "([])";
        System.out.println("Test 4 输入: " + s4);
        System.out.println("Test 4 输出: " + solution.isValid(s4));
        // 期望输出: true

        // 测试用例 5（边界情况：空字符串）
        String s5 = "";
        System.out.println("Test 5 输入: " + s5);
        System.out.println("Test 5 输出: " + solution.isValid(s5));
        // 期望输出: true

        // 测试用例 6（边界情况：单个左括号，未闭合）
        String s6 = "(";
        System.out.println("Test 6 输入: " + s6);
        System.out.println("Test 6 输出: " + solution.isValid(s6));
        // 期望输出: false

        // 测试用例 7（边界情况：交错闭合 "([)]" 不符合正确的顺序）
        String s7 = "([)]";
        System.out.println("Test 7 输入: " + s7);
        System.out.println("Test 7 输出: " + solution.isValid(s7));
        // 期望输出: false
    }
}

/*
 * 备选思路：只用一个栈、不用哈希映射
 * 遇到左括号时压入与之配对的右括号；遇到右括号时直接与栈顶比对：
 * 栈空或不相等返回 false，相等则弹出。省去 Map，代码更简短。
 */
