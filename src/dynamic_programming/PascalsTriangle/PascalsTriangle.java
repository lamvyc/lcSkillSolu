package dynamic_programming.PascalsTriangle;

import java.util.*;

/**
 * 杨辉三角
 * <p>
 * 给定一个非负整数 numRows，生成杨辉三角的前 numRows 行。
 * 在杨辉三角中，每个数是它左上方和右上方的数的和。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：numRows = 5
 * 输出：[[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：numRows = 1
 * 输出：[[1]]
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/pascals-triangle/">LeetCode 118. 杨辉三角</a>
 */
public class PascalsTriangle {

    /**
     * 生成杨辉三角的前 numRows 行。
     * <p>
     * 使用动态规划逐行生成：每一行的第一个和最后一个元素固定为 1，
     * 中间元素等于上一行相邻两数之和，即 row.get(j - 1) + row.get(j)，
     * 当前行只依赖上一行，因此按行依次构建即可。
     * </p>
     *
     * @param numRows 需要生成的行数（非负整数）
     * @return 杨辉三角前 numRows 行构成的列表
     */
    public List<List<Integer>> generate(int numRows) {
        // 结果列表，存放每一行
        List<List<Integer>> result = new ArrayList<>();

        // 逐行生成，第 i 行有 i + 1 个元素（i 从 0 开始）
        for (int i = 0; i < numRows; i++) {
            // 当前行
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                // 每行第一个（j == 0）和最后一个（j == i）元素为 1
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    // 中间元素 = 上一行相邻两数之和
                    List<Integer> prev = result.get(i - 1);
                    row.add(prev.get(j - 1) + prev.get(j));
                }
            }
            // 将当前行加入结果
            result.add(row);
        }
        return result;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        PascalsTriangle solution = new PascalsTriangle();

        // 测试用例 1（5 行）
        System.out.println("Test 1 输入: numRows = 5");
        System.out.println("Test 1 输出: " + solution.generate(5));
        // 期望输出: [[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]

        // 测试用例 2（1 行）
        System.out.println("Test 2 输入: numRows = 1");
        System.out.println("Test 2 输出: " + solution.generate(1));
        // 期望输出: [[1]]

        // 测试用例 3（边界情况：0 行，返回空列表）
        System.out.println("Test 3 输入: numRows = 0");
        System.out.println("Test 3 输出: " + solution.generate(0));
        // 期望输出: []

        // 测试用例 4（2 行）
        System.out.println("Test 4 输入: numRows = 2");
        System.out.println("Test 4 输出: " + solution.generate(2));
        // 期望输出: [[1], [1, 1]]
    }
}
