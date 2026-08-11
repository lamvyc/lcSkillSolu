package basic.ArrayExample;

import java.util.*;

public class ArrayExample {
    public static void main(String[] args) {
        // =========================
        // 1. 声明、排序、遍历
        // =========================
        int[] arr = {5, 2, 8, 1, 9};
        Arrays.sort(arr);
        System.out.println("排序后: " + Arrays.toString(arr));
        // 输出：排序后: [1, 2, 5, 8, 9]

        // 普通for遍历（LeetCode高频）
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        // 输出：1 2 5 8 9

        // 增强for遍历
        for (int num : arr) {
            System.out.print(num + " ");
        }
        // 输出：1 2 5 8 9

        // =========================
        // 2. 数组修改
        // =========================
        arr[0] = 100;
        System.out.println("\n修改元素: " + Arrays.toString(arr));
        // 输出：修改元素: [100, 2, 5, 8, 9]

        // =========================
        // 3. 数组拷贝（扩容/截取）
        // =========================
        int[] copy = Arrays.copyOf(arr, 3);
        System.out.println("拷贝前3个: " + Arrays.toString(copy));
        // 输出：拷贝前3个: [100, 2, 5]

        // =========================
        // 4. 数组填充
        // 常用于：DP初始化、标记数组
        // =========================
        int[] nums = new int[5];
        Arrays.fill(nums, -1);
        System.out.println("填充数组: " + Arrays.toString(nums));
        // 输出：填充数组: [-1, -1, -1, -1, -1]

        // =========================
        // 5. 二分查找
        // 注意：数组必须有序
        // =========================
        int[] sorted = {1, 3, 5, 7, 9};
        int index = Arrays.binarySearch(sorted, 5);
        System.out.println("元素5下标: " + index);
        // 输出：元素5下标: 2

        // =========================
        // 6. 数组转List
        // 注意：
        // Arrays.asList()固定长度
        // 不能add/remove
        // 必须用new ArrayList包装，否则不能增删
        // =========================
        String[] strArr = {"A", "B", "C"};
        List<String> list = new ArrayList<>(Arrays.asList(strArr));
        list.add("D");
        System.out.println("数组转List: " + list);
        // 输出：数组转List: [A, B, C, D]

        // =========================
        // 7. Arrays.asList()陷阱
        // =========================
        List<String> fixedList = Arrays.asList("A", "B", "C");
        fixedList.set(0, "X");
        System.out.println("修改元素: " + fixedList);
        // 输出：修改元素: [X, B, C]
        // fixedList.add("D");
        // 报错：UnsupportedOperationException

        // =========================
        // 8. 数组增加（数组无add）
        // 通过创建新数组实现
        // =========================
        int[] oldArr = {1, 2, 3};
        oldArr = Arrays.copyOf(oldArr, oldArr.length + 1);
        oldArr[3] = 4;
        System.out.println("数组扩容: " + Arrays.toString(oldArr));
        // 输出：数组扩容: [1, 2, 3, 4]

        // =========================
        // 9. 数组删除（数组无remove）
        // 覆盖+创建新数组
        // =========================
        int[] source = {10, 20, 30, 40};
        int[] result = new int[source.length - 1];
        for (int i = 0, j = 0; i < source.length; i++) {
            if (i != 1) {
                result[j++] = source[i];
            }
        }
        System.out.println("删除元素: " + Arrays.toString(result));
        // 输出：删除元素: [10, 30, 40]

        // =========================
        // 10. 数组与字符串转换
        // =========================
        String[] languages = {"Java", "Python", "Go"};
        String str = String.join("-", languages);
        System.out.println("数组转字符串: " + str);
        // 输出：数组转字符串: Java-Python-Go

        String text = "Java,Python,Go";
        String[] textArr = text.split(",");
        System.out.println("字符串转数组: " + Arrays.toString(textArr));
        // 输出：字符串转数组: [Java, Python, Go]

        // =========================
        // 11. String 与 char[] 转换
        // LeetCode字符串题高频
        // =========================
        String s = "abc";
        char[] chars = s.toCharArray();
        System.out.println("String转char[]: " + Arrays.toString(chars));
        // 输出：String转char[]: [a, b, c]

        String newStr = new String(chars);
        System.out.println("char[]转String: " + newStr);
        // 输出：char[]转String: abc

        // =========================
        // 12. 数组引用复制陷阱
        // =========================
        int[] a = {1, 2, 3};
        int[] b = a;
        b[0] = 100;
        System.out.println("引用复制: " + Arrays.toString(a));
        // 输出：引用复制: [100, 2, 3]

        // 正确复制
        int[] c = Arrays.copyOf(a, a.length);
        c[0] = 200;
        System.out.println("深度复制: " + Arrays.toString(c));
        System.out.println("原数组: " + Arrays.toString(a));
        // 输出：
        // 深度复制: [200, 2, 3]
        // 原数组: [100, 2, 3]
      
        // =========================
	    // 13. 二维数组排序（按第一列升序）
	    // LeetCode 56题 合并区间 必备
	    // =========================
	    int[][] intervals = {{3,4}, {1,2}, {5,6}, {1,3}};
        // 按每个子数组的第一个元素升序排列
        Arrays.sort(intervals, (x, y) -> x[0] - y[0]);
        System.out.println("二维数组排序: " + Arrays.deepToString(intervals));
        // 输出：二维数组排序: [[1, 2], [1, 3], [3, 4], [5, 6]]

        // 如果想按第二列降序（a[1] - b[1] 是升序，反过来 b[1] - a[1] 是降序）
        Arrays.sort(intervals, (x, y) -> y[1] - x[1]);
        System.out.println("按第二列降序: " + Arrays.deepToString(intervals));
        // 输出：按第二列降序: [[1, 3], [3, 4], [1, 2], [5, 6]]
    }
}
