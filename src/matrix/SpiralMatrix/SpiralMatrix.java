package matrix.SpiralMatrix;

import java.util.*;

/**
 * 螺旋矩阵
 * <p>
 * 给你一个 m 行 n 列的矩阵 matrix，请按照顺时针螺旋顺序，返回矩阵中的所有元素。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
 * 输出：[1,2,3,6,9,8,7,4,5]
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
 * 输出：[1,2,3,4,8,12,11,10,9,5,6,7]
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/spiral-matrix/">LeetCode 54. 螺旋矩阵</a>
 */
public class SpiralMatrix {

    /**
     * 按照顺时针螺旋顺序返回矩阵中的所有元素。
     * <p>
     * 使用四个边界 top / bottom / left / right 收缩模拟螺旋遍历：
     * 先从左到右遍历上边（遍历后 top++），再从上到下遍历右边（遍历后 right--），
     * 然后若 top &lt;= bottom 从右到左遍历下边（遍历后 bottom--），
     * 最后若 left &lt;= right 从下到上遍历左边（遍历后 left++），
     * 重复以上过程，直到收集到的元素个数等于 m * n。
     * </p>
     *
     * @param matrix m 行 n 列的矩阵
     * @return 按顺时针螺旋顺序排列的矩阵元素列表
     */
    public List<Integer> spiralOrder(int[][] matrix) {
        // 结果列表
        List<Integer> result = new ArrayList<>();
        // 空矩阵直接返回空列表
        if (matrix == null || matrix.length == 0) {
            return result;
        }

        // 初始化四个边界
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        // 只要结果数量还没达到矩阵元素总数，就继续螺旋遍历
        while (result.size() < matrix.length * matrix[0].length) {
            // 1. 从左到右遍历上边（top 行），遍历完上边界下移
            for (int j = left; j <= right; j++) {
                result.add(matrix[top][j]);
            }
            top++;

            // 2. 从上到下遍历右边（right 列），遍历完右边界左移
            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--;

            // 3. 若还有行未遍历，从右到左遍历下边（bottom 行），遍历完下边界上移
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    result.add(matrix[bottom][j]);
                }
                bottom--;
            }

            // 4. 若还有列未遍历，从下到上遍历左边（left 列），遍历完左边界右移
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }
        return result;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        SpiralMatrix solution = new SpiralMatrix();

        // 测试用例 1（3x3 矩阵）
        int[][] matrix1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("Test 1 输入: ");
        printMatrix(matrix1);
        System.out.println("Test 1 输出: " + solution.spiralOrder(matrix1));
        // 期望输出: [1, 2, 3, 6, 9, 8, 7, 4, 5]

        // 测试用例 2（3x4 矩阵）
        int[][] matrix2 = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        System.out.println("Test 2 输入: ");
        printMatrix(matrix2);
        System.out.println("Test 2 输出: " + solution.spiralOrder(matrix2));
        // 期望输出: [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]

        // 测试用例 3（边界情况：1x1 矩阵）
        int[][] matrix3 = {{1}};
        System.out.println("Test 3 输入: ");
        printMatrix(matrix3);
        System.out.println("Test 3 输出: " + solution.spiralOrder(matrix3));
        // 期望输出: [1]

        // 测试用例 4（边界情况：单行矩阵）
        int[][] matrix4 = {{1, 2, 3}};
        System.out.println("Test 4 输入: ");
        printMatrix(matrix4);
        System.out.println("Test 4 输出: " + solution.spiralOrder(matrix4));
        // 期望输出: [1, 2, 3]

        // 测试用例 5（边界情况：单列矩阵）
        int[][] matrix5 = {{1}, {2}, {3}};
        System.out.println("Test 5 输入: ");
        printMatrix(matrix5);
        System.out.println("Test 5 输出: " + solution.spiralOrder(matrix5));
        // 期望输出: [1, 2, 3]

        // 测试用例 6（边界情况：空矩阵）
        int[][] matrix6 = {};
        System.out.println("Test 6 输入: ");
        printMatrix(matrix6);
        System.out.println("Test 6 输出: " + solution.spiralOrder(matrix6));
        // 期望输出: []
    }

    /**
     * 辅助方法：打印二维矩阵
     *
     * @param matrix 二维矩阵
     */
    private static void printMatrix(int[][] matrix) {
        System.out.print("[");
        for (int i = 0; i < matrix.length; i++) {
            System.out.print("[");
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j]);
                if (j < matrix[i].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.print("]");
            if (i < matrix.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
