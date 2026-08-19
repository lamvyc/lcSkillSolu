package hash_table.HappyNumber;

import java.util.*;

/**
 * 快乐数
 * <p>
 * 编写一个算法来判断一个数 n 是不是快乐数。
 * 快乐数定义为：对于一个正整数，每一次将该数替换为它每个位置上的数字的平方和，
 * 然后重复这个过程直到这个数变为 1，也可能是无限循环但始终变不到 1。
 * 如果可以变为 1，那么这个数就是快乐数。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：n = 19
 * 输出：true
 * 解释：1²+9²=82 → 8²+2²=68 → 6²+8²=100 → 1²+0²+0²=1
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：n = 2
 * 输出：false
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/happy-number/">LeetCode 202. 快乐数</a>
 */
public class HappyNumber {

    /**
     * 判断一个数是否为快乐数。
     * <p>
     * 用 HashSet 记录过程中出现过的数：若某次结果等于 1，则是快乐数；
     * 若某次结果重复出现，说明进入了循环，永远到不了 1，返回 false。
     * </p>
     *
     * @param n 正整数
     * @return 是快乐数返回 true，否则返回 false
     */
    public boolean isHappy(int n) {
        // 备选思路：快慢指针（Floyd 判圈），slow 每次算一次平方和，fast 每次算两次，
        // 若两者相遇说明进入了循环，不是快乐数（空间 O(1)）
        /*
          int slow = n, fast = getNext(n);
          while (fast != 1 && slow != fast) {
              slow = getNext(slow);
              fast = getNext(getNext(fast));
          }
          return fast == 1;
         */

        // 记录出现过的数，用于检测循环
        Set<Integer> seen = new HashSet<>();

        // 循环直到结果为 1 或出现重复的数
        while (n != 1 && !seen.contains(n)) {
            // 记录当前数
            seen.add(n);
            // 计算各位数字的平方和，作为下一轮的数
            n = getNext(n);
        }

        // 退出循环说明 n == 1（快乐数）或出现循环（不是快乐数）
        return n == 1;
    }

    /**
     * 计算一个数各位数字的平方和。
     *
     * @param n 当前数
     * @return 各位数字的平方和
     */
    private int getNext(int n) {
        int sum = 0;
        while (n > 0) {
            // 取最低位数字
            int digit = n % 10;
            // 累加该位的平方
            sum += digit * digit;
            // 去掉最低位
            n /= 10;
        }
        return sum;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        HappyNumber solution = new HappyNumber();

        // 测试用例 1
        System.out.println("Test 1 输入: n = 19");
        System.out.println("Test 1 输出: " + solution.isHappy(19));
        // 期望输出: true

        // 测试用例 2
        System.out.println("Test 2 输入: n = 2");
        System.out.println("Test 2 输出: " + solution.isHappy(2));
        // 期望输出: false

        // 测试用例 3（边界情况：n = 1）
        System.out.println("Test 3 输入: n = 1");
        System.out.println("Test 3 输出: " + solution.isHappy(1));
        // 期望输出: true

        // 测试用例 4（边界情况：n = 7，也是快乐数）
        System.out.println("Test 4 输入: n = 7");
        System.out.println("Test 4 输出: " + solution.isHappy(7));
        // 期望输出: true

        // 测试用例 5（非快乐数示例）
        System.out.println("Test 5 输入: n = 3");
        System.out.println("Test 5 输出: " + solution.isHappy(3));
        // 期望输出: false
    }
}
