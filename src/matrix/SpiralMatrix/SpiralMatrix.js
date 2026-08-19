/**
 * 螺旋矩阵
 *
 * 给你一个 m 行 n 列的矩阵 matrix，请按照顺时针螺旋顺序，返回矩阵中的所有元素。
 *
 * @example
 * 输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
 * 输出：[1,2,3,6,9,8,7,4,5]
 *
 * @example
 * 输入：matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
 * 输出：[1,2,3,4,8,12,11,10,9,5,6,7]
 *
 * @param {number[][]} matrix - m 行 n 列的矩阵
 * @return {number[]} 按顺时针螺旋顺序排列的矩阵元素数组
 */
var spiralOrder = function(matrix) {
    // 结果数组
    const result = [];
    // 空矩阵直接返回空数组
    if (matrix === null || matrix.length === 0) {
        return result;
    }

    // 初始化四个边界
    let top = 0;
    let bottom = matrix.length - 1;
    let left = 0;
    let right = matrix[0].length - 1;

    // 只要结果数量还没达到矩阵元素总数，就继续螺旋遍历
    while (result.length < matrix.length * matrix[0].length) {
        // 1. 从左到右遍历上边（top 行），遍历完上边界下移
        for (let j = left; j <= right; j++) {
            result.push(matrix[top][j]);
        }
        top++;

        // 2. 从上到下遍历右边（right 列），遍历完右边界左移
        for (let i = top; i <= bottom; i++) {
            result.push(matrix[i][right]);
        }
        right--;

        // 3. 若还有行未遍历，从右到左遍历下边（bottom 行），遍历完下边界上移
        if (top <= bottom) {
            for (let j = right; j >= left; j--) {
                result.push(matrix[bottom][j]);
            }
            bottom--;
        }

        // 4. 若还有列未遍历，从下到上遍历左边（left 列），遍历完左边界右移
        if (left <= right) {
            for (let i = bottom; i >= top; i--) {
                result.push(matrix[i][left]);
            }
            left++;
        }
    }
    return result;
};

/**
 * 测试入口
 */
(function test() {
    console.log('=== 54. 螺旋矩阵 测试 ===\n');

    // 测试用例 1（3x3 矩阵）
    const matrix1 = [[1, 2, 3], [4, 5, 6], [7, 8, 9]];
    console.log('Test 1 输入:', matrix1);
    console.log('Test 1 输出:', spiralOrder(matrix1));
    // 期望输出: [1, 2, 3, 6, 9, 8, 7, 4, 5]

    // 测试用例 2（3x4 矩阵）
    const matrix2 = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12]];
    console.log('Test 2 输入:', matrix2);
    console.log('Test 2 输出:', spiralOrder(matrix2));
    // 期望输出: [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]

    // 测试用例 3（边界情况：1x1 矩阵）
    const matrix3 = [[1]];
    console.log('Test 3 输入:', matrix3);
    console.log('Test 3 输出:', spiralOrder(matrix3));
    // 期望输出: [1]

    // 测试用例 4（边界情况：单行矩阵）
    const matrix4 = [[1, 2, 3]];
    console.log('Test 4 输入:', matrix4);
    console.log('Test 4 输出:', spiralOrder(matrix4));
    // 期望输出: [1, 2, 3]

    // 测试用例 5（边界情况：单列矩阵）
    const matrix5 = [[1], [2], [3]];
    console.log('Test 5 输入:', matrix5);
    console.log('Test 5 输出:', spiralOrder(matrix5));
    // 期望输出: [1, 2, 3]

    // 测试用例 6（边界情况：空矩阵）
    const matrix6 = [];
    console.log('Test 6 输入:', matrix6);
    console.log('Test 6 输出:', spiralOrder(matrix6));
    // 期望输出: []
})();


/**
 * // 方式 2：按层（圈）递归遍历
 * // 每次取当前矩阵最外圈，然后递归处理去掉外圈后的内部矩阵
 * var spiralOrder = function(matrix) {
 *     const result = [];
 *     if (matrix.length === 0) return result;
 *     // 遍历最外圈：上边、右边、下边、左边
 *     const top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
 *     for (let j = left; j <= right; j++) result.push(matrix[top][j]);
 *     for (let i = top + 1; i <= bottom; i++) result.push(matrix[i][right]);
 *     if (top < bottom) for (let j = right - 1; j >= left; j--) result.push(matrix[bottom][j]);
 *     if (left < right) for (let i = bottom - 1; i > top; i--) result.push(matrix[i][left]);
 *     // 内部矩阵为空时终止
 *     if (top + 1 <= bottom - 1 && left + 1 <= right - 1) {
 *         const inner = matrix.slice(1, -1).map(row => row.slice(1, -1));
 *         result.push(...spiralOrder(inner));
 *     }
 *     return result;
 * };
 * */
