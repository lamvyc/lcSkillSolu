package basic.ArrayExample;

import java.util.*;

/**
 * 数组 刷题速查
 *
 * 索引：
 * 1. 声明、排序、遍历
 * 2. 数组修改
 * 3. 数组拷贝（扩容/截取）
 * 4. 数组填充（DP初始化、标记数组）
 * 5. 二分查找
 * 6. 数组转 List（Arrays.asList 陷阱）
 * 7. 数组增删（数组无 add/remove，用 copyOf 或新建数组）
 * 8. 数组与字符串转换
 * 9. String 与 char[] 转换
 * 10. 数组引用复制陷阱（深拷贝 vs 浅拷贝）
 * 11. 二维数组排序
 * 12. 面试坑：int[] 不能 lambda 自定义排序
 * 13. 面试坑：二维数组深拷贝
 */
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
        // Arrays.asList() 固定长度
        // 不能 add/remove
        // 必须用 new ArrayList 包装，否则不能增删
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

        // ❌ 错误！会把整个 int[] 当做一个元素
        // 原因：泛型不支持基本类型，int[] 作为一个整体被当成一个对象。
        int[] arr1 = {1, 2, 3};
        List<int[]> list1 = Arrays.asList(arr1);
        System.out.println(list1.size());  // 输出 1，不是 3！

        // ✅ 正确：使用包装类
        Integer[] arr2 = {1, 2, 3};
        List<Integer> list2 = Arrays.asList(arr2);
        System.out.println(list2.size());  // 输出 3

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

        // =========================
        // 14. 面试坑：int[] 不能直接 lambda 自定义排序
        // Arrays.sort(int[], comparator) 编译不过
        // int[] 只能 Arrays.sort(arr) 全序升序
        // =========================
        // int[] intArr = {3, 1, 2};
        // Arrays.sort(intArr, (a, b) -> b - a);   // 编译错误！
        // 正确姿势：先转 Integer[] 再自定义排序
        Integer[] intArr = {3, 1, 2};
        Arrays.sort(intArr, (x, y) -> y - x);
        System.out.println("Integer[]降序: " + Arrays.toString(intArr));
        // 输出：Integer[]降序: [3, 2, 1]

        // =========================
        // 15. 面试坑：二维数组深拷贝
        // clone() / Arrays.copyOf 对二维数组是浅拷贝
        // 只复制了外层引用，内层数组还是同一个
        // =========================
        int[][] original = {{1, 2}, {3, 4}};
        int[][] shallow = original.clone();
        shallow[0][0] = 99;
        System.out.println("浅拷贝改内层影响原数组: " + Arrays.deepToString(original));
        // 输出：浅拷贝改内层影响原数组: [[99, 2], [3, 4]]

        // 需要深拷贝：手动逐行复制
        int[][] deep = new int[original.length][];
        for (int i = 0; i < original.length; i++) {
            deep[i] = Arrays.copyOf(original[i], original[i].length);
        }
        deep[0][0] = 100;
        System.out.println("深拷贝改内层不影响原数组: " + Arrays.deepToString(original));
        // 输出：深拷贝改内层不影响原数组: [[99, 2], [3, 4]]
        // 合并区间/矩阵题结果要存回时注意：避免直接存原数组引用
    }
}