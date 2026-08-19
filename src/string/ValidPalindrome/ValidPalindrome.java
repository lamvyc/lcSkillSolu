package string.ValidPalindrome;

/**
 * 验证回文串
 * <p>
 * 如果在将所有大写字符转换为小写字符、并移除所有非字母数字字符之后，
 * 短语正着读和反着读都一样，则可以认为该短语是一个回文串。
 * 字母和数字都属于字母数字字符。给你一个字符串 s，如果是回文串返回 true，否则返回 false。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：s = "A man, a plan, a canal: Panama"
 * 输出：true
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：s = "race a car"
 * 输出：false
 * </pre>
 *
 * <b>示例 3：</b>
 * <pre>
 * 输入：s = " "
 * 输出：true
 * 解释：移除非字母数字字符后为空串 ""，空串正反读都一样
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/valid-palindrome/">LeetCode 125. 验证回文串</a>
 */
public class ValidPalindrome {

    /**
     * 判断字符串是否为回文串。
     * <p>
     * 使用双指针法：left 从头部开始，right 从尾部开始，
     * 先跳过所有非字母数字字符，再把两侧字母统一转为小写后比较，
     * 一旦不相等就返回 false，直到两个指针相遇返回 true。
     * </p>
     *
     * @param s 待判断的字符串
     * @return 如果是回文串返回 true，否则返回 false
     */
    public boolean isPalindrome(String s) {
        // 双指针初始化：left 指向字符串头部，right 指向字符串尾部
        int left = 0;
        int right = s.length() - 1;

        // 当 left < right 时，持续向中间扫描
        while (left < right) {
            // 跳过左侧所有非字母数字字符
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // 跳过右侧所有非字母数字字符
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // 将两侧字符统一转为小写后比较，不相等则不是回文串
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            // 指针向中间移动
            left++;
            right--;
        }
        // 所有对应字符都相等，是回文串
        return true;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        ValidPalindrome solution = new ValidPalindrome();

        // 测试用例 1
        String s1 = "A man, a plan, a canal: Panama";
        System.out.println("Test 1 输入: \"" + s1 + "\"");
        System.out.println("Test 1 输出: " + solution.isPalindrome(s1));
        // 期望输出: true

        // 测试用例 2
        String s2 = "race a car";
        System.out.println("Test 2 输入: \"" + s2 + "\"");
        System.out.println("Test 2 输出: " + solution.isPalindrome(s2));
        // 期望输出: false

        // 测试用例 3（边界情况：全部为非字母数字字符，移除非字母数字后为空串 ""）
        String s3 = " ";
        System.out.println("Test 3 输入: \"" + s3 + "\"");
        System.out.println("Test 3 输出: " + solution.isPalindrome(s3));
        // 期望输出: true

        // 测试用例 4（边界情况：空串）
        String s4 = "";
        System.out.println("Test 4 输入: \"" + s4 + "\"");
        System.out.println("Test 4 输出: " + solution.isPalindrome(s4));
        // 期望输出: true

        // 测试用例 5（边界情况：数字与字母不相等，0P 不是回文）
        String s5 = "0P";
        System.out.println("Test 5 输入: \"" + s5 + "\"");
        System.out.println("Test 5 输出: " + solution.isPalindrome(s5));
        // 期望输出: false

        // 测试用例 6（边界情况：下划线等符号被忽略）
        String s6 = "ab_a";
        System.out.println("Test 6 输入: \"" + s6 + "\"");
        System.out.println("Test 6 输出: " + solution.isPalindrome(s6));
        // 期望输出: true
    }
}

/*
 * 知识点：
 * - Character.isLetterOrDigit(char)：判断字符是否为字母或数字
 * - Character.toLowerCase(char)：将大写字母转为小写（对数字无影响）
 * - 双指针从两端向中间扫描，遇到无效字符时跳过，时间复杂度 O(n)
 *
 * 备选思路：先过滤成纯小写字母数字串，再反转比较。
 * public boolean isPalindrome(String s) {
 *     // 用 StringBuilder 过滤：只保留字母数字字符并统一转为小写
 *     StringBuilder sb = new StringBuilder();
 *     for (char c : s.toCharArray()) {
 *         if (Character.isLetterOrDigit(c)) {
 *             sb.append(Character.toLowerCase(c));
 *         }
 *     }
 *     String filtered = sb.toString();
 *     // 反转后与原串比较是否相等
 *     return filtered.equals(new StringBuilder(filtered).reverse().toString());
 * }
 */
