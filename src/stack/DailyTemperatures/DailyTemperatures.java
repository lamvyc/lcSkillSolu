package stack.DailyTemperatures;

import java.util.*;

/**
 * 每日温度
 * <p>
 * 给定一个整数数组 temperatures，表示每天的温度，返回一个数组 answer，
 * 其中 answer[i] 是指对于第 i 天，下一个更高温度出现在几天后。
 * 如果气温在这之后都不会升高，请在该位置用 0 来代替。
 * </p>
 *
 * <b>示例 1：</b>
 * <pre>
 * 输入：temperatures = [73,74,75,71,69,72,76,73]
 * 输出：[1,1,4,2,1,1,0,0]
 * </pre>
 *
 * <b>示例 2：</b>
 * <pre>
 * 输入：temperatures = [30,40,50,60]
 * 输出：[1,1,1,0]
 * </pre>
 *
 * <b>示例 3：</b>
 * <pre>
 * 输入：temperatures = [30,60,90]
 * 输出：[1,1,0]
 * </pre>
 *
 * @see <a href="https://leetcode.cn/problems/daily-temperatures/">LeetCode 739. 每日温度</a>
 */
public class DailyTemperatures {

    /**
     * 计算每一天需要等待多少天才能等到更高温度。
     * <p>
     * 单调栈（单调递减栈：从栈底到栈顶对应的温度单调递减），栈中存下标：
     * 从左到右遍历温度，只要当前温度高于栈顶下标对应的温度，就说明栈顶那天的
     * "下一个更高温度"就是今天，弹出栈顶并计算天数差 answer[栈顶] = i - 栈顶，
     * 直到栈空或栈顶温度不低于当前温度，最后把当前下标入栈。
     * 每个下标至多入栈、出栈各一次，总时间复杂度 O(n)。
     * </p>
     *
     * @param temperatures 每天的温度数组
     * @return answer 数组，answer[i] 表示第 i 天等待更高温度的天数
     */
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        // 结果数组，默认全 0（后面没有更高温度的天保持 0）
        int[] answer = new int[n];
        // 单调递减栈：存下标，栈底到栈顶对应的温度单调递减
        // 使用 Deque 接口（ArrayDeque 实现）作为栈：
        // Deque 是接口、更现代且性能更好，Stack 是继承自 Vector 的遗留类
        Deque<Integer> stack = new ArrayDeque<>();

        // 从左到右遍历每一天
        for (int i = 0; i < n; i++) {
            // 当前温度比栈顶下标对应的温度更高时，栈顶那天的答案就是今天
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                int prev = stack.pop();
                // 天数差：今天 - 那天的下标
                answer[prev] = i - prev;
            }
            // 栈为空或栈顶温度不低于当前温度时，把当前下标入栈
            stack.push(i);
        }
        // 遍历结束后栈中剩余的下标找不到更高的温度，answer 保持 0
        return answer;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        DailyTemperatures solution = new DailyTemperatures();

        // 测试用例 1
        int[] t1 = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println("Test 1 输入: " + Arrays.toString(t1));
        System.out.println("Test 1 输出: " + Arrays.toString(solution.dailyTemperatures(t1)));
        // 期望输出: [1, 1, 4, 2, 1, 1, 0, 0]

        // 测试用例 2
        int[] t2 = {30, 40, 50, 60};
        System.out.println("Test 2 输入: " + Arrays.toString(t2));
        System.out.println("Test 2 输出: " + Arrays.toString(solution.dailyTemperatures(t2)));
        // 期望输出: [1, 1, 1, 0]

        // 测试用例 3
        int[] t3 = {30, 60, 90};
        System.out.println("Test 3 输入: " + Arrays.toString(t3));
        System.out.println("Test 3 输出: " + Arrays.toString(solution.dailyTemperatures(t3)));
        // 期望输出: [1, 1, 0]

        // 测试用例 4（边界情况：温度单调递减，永远等不到更高温度）
        int[] t4 = {90, 80, 70, 60};
        System.out.println("Test 4 输入: " + Arrays.toString(t4));
        System.out.println("Test 4 输出: " + Arrays.toString(solution.dailyTemperatures(t4)));
        // 期望输出: [0, 0, 0, 0]

        // 测试用例 5（边界情况：只有一天）
        int[] t5 = {50};
        System.out.println("Test 5 输入: " + Arrays.toString(t5));
        System.out.println("Test 5 输出: " + Arrays.toString(solution.dailyTemperatures(t5)));
        // 期望输出: [0]
    }
}

/*
 * 单调栈思想：
 * 暴力解法对每一天向后扫描是 O(n^2)。单调栈的核心是"淘汰"不可能再
 * 成为答案的下标：栈内温度从栈底到栈顶严格递减，当新温度更高时，
 * 栈顶那些更低的温度已经等到了它们各自的"下一个更高温度"，可以安全出栈，
 * 因此每个下标只会入栈、出栈各一次，整体 O(n)。
 */
