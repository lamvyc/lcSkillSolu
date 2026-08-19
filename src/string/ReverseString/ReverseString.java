package string.ReverseString;

/**
 * 反转字符串
 * <p>
 * 编写一个函数，其作用是将输入的字符串反转过来。输入字符串以字符数组 char[] 的形式给出。
 * 不要给另外的数组分配额外的空间，你必须原地修改输入数组、使用 O(1) 的额外空间解决这一问题。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：s = ["h","e","l","l","o"]
 * 输出：["o","l","l","e","h"]
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：s = ["H","a","n","n","a","h"]
 * 输出：["h","a","n","n","a","H"]
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/reverse-string/">LeetCode 344. 反转字符串</a>
 */
public class ReverseString {

    /**
     * 原地反转字符数组。
     * <p>
     * 使用双指针法，left 从头部开始，right 从尾部开始，
     * 交换两个指针指向的字符，然后 left++，right--，
     * 直到 left >= right。
     * </p>
     *
     * @param s 需要反转的字符数组
     */
    public void reverseString(char[] s) {
        // 双指针初始化：left 指向数组第一个元素，right 指向数组最后一个元素
        int left = 0;
        int right = s.length - 1;

        // 当 left < right 时，持续交换
        while (left < right) {
            // 交换 s[left] 和 s[right]
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            // 指针向中间移动
            left++;
            right--;
        }
        // 当 left >= right 时，整个数组已反转完成
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        ReverseString solution = new ReverseString();

        // 测试用例 1
        char[] s1 = {'h', 'e', 'l', 'l', 'o'};
        System.out.print("Test 1 输入: ");
        printArray(s1);
        solution.reverseString(s1);
        System.out.print("Test 1 输出: ");
        printArray(s1);
        // 期望输出: ['o','l','l','e','h']

        // 测试用例 2
        char[] s2 = {'H', 'a', 'n', 'n', 'a', 'h'};
        System.out.print("Test 2 输入: ");
        printArray(s2);
        solution.reverseString(s2);
        System.out.print("Test 2 输出: ");
        printArray(s2);
        // 期望输出: ['h','a','n','n','a','H']

        // 测试用例 3（边界情况：空数组）
        char[] s3 = {};
        System.out.print("Test 3 输入: ");
        printArray(s3);
        solution.reverseString(s3);
        System.out.print("Test 3 输出: ");
        printArray(s3);
        // 期望输出: []

        // 测试用例 4（边界情况：单字符）
        char[] s4 = {'a'};
        System.out.print("Test 4 输入: ");
        printArray(s4);
        solution.reverseString(s4);
        System.out.print("Test 4 输出: ");
        printArray(s4);
        // 期望输出: ['a']
    }

    /**
     * 辅助方法：打印字符数组
     *
     * @param arr 字符数组
     */
    private static void printArray(char[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print("\"" + arr[i] + "\"");
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}

/**
 *char[] 是“字符数组”，String[] 是“字符串数组”。
 * |      | `char[]`        | `String[]`      |
 * | ---- | --------------- | --------------- |
 * | 元素类型 | `char`          | `String`        |
 * | 一个元素 | `'a'`           | `"abc"`         |
 * | 表示   | 一组字符            | 一组字符串           |
 * | 示例   | `{'a','b','c'}` | `{"a","b","c"}` |
 * | 常见用途 | 操作字符串中的字符       | 保存多个字符串         |
 *
 *
 * | 类型         | 获取第 i 个元素       |
 * | ---------- | --------------- |
 * | `String`   | `str.charAt(i)` |
 * | `char[]`   | `chars[i]`      |
 * | `String[]` | `strs[i]`       |
 * | `int[]`    | `nums[i]`       |
 * */