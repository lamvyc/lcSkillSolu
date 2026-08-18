package basic.SortAndConvert;

import java.util.*;

/**
 * 排序与转换 刷题速查
 *
 * 索引：
 * 1. List 排序（Collections.sort / list.sort）
 * 2. 降序（Comparator.comparingInt/reverseOrder）
 * 3. 自定义对象排序
 * 4. List 去重（HashSet 无序 / LinkedHashSet 保序）
 * 5. List / Set / Array 互转
 * 6. 集合常用操作（reverse / swap）
 * 7. 数组比较（Arrays.equals）
 * 8. 面试坑：int[] 不能 lambda 自定义排序
 */
public class SortAndConvert {
    public static void main(String[] args) {
        // =========================
        // 1. List排序
        // =========================
        List<Integer> list = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5));
        // 升序
        Collections.sort(list);
        System.out.println("升序: " + list);
        // 输出：升序: [1,1,3,4,5]

        // 降序（用 reverseOrder 避免 lambda 手写）
        list.sort(Comparator.reverseOrder());
        System.out.println("降序: " + list);
        // 输出：降序: [5,4,3,1,1]

        // =========================
        // 2. List.sort排序
        // 推荐写法
        // =========================
        list.sort(Integer::compareTo);
        System.out.println("List排序: " + list);
        // 输出：List排序: [1,1,3,4,5]

        // =========================
        // 3. 自定义对象排序
        // =========================
        class User {
            String name;
            int age;

            User(String name, int age) {
                this.name = name;
                this.age = age;
            }

            public String toString() {
                return name + ":" + age;
            }
        }

        List<User> users = new ArrayList<>();
        users.add(new User("Tom", 20));
        users.add(new User("Jack", 18));
        users.add(new User("Bob", 25));
        // 按年龄升序（comparingInt 简洁写法）
        users.sort(Comparator.comparingInt(u -> u.age));
        System.out.println("年龄排序: " + users);
        // 输出：年龄排序:[Jack:18,Tom:20,Bob:25]

        // =========================
        // 4. List去重
        // =========================
        List<Integer> withDup = new ArrayList<>(Arrays.asList(1, 2, 2, 3, 3, 3));
        // HashSet去重（无序）
        Set<Integer> set = new HashSet<>(withDup);
        List<Integer> unique = new ArrayList<>(set);
        System.out.println("HashSet去重: " + unique);
        // 输出：HashSet去重:[1,2,3]（顺序可能变化）

        // 保留原顺序去重
        Set<Integer> orderedSet = new LinkedHashSet<>(withDup);
        System.out.println("保序去重: " + orderedSet);
        // 输出：保序去重:[1,2,3]

        // =========================
        // 5. List / Set / Array互转
        // =========================
        // List -> Set
        List<Integer> nums = Arrays.asList(1, 2, 3, 3);
        Set<Integer> numSet = new HashSet<>(nums);
        System.out.println("List转Set: " + numSet);
        // 输出：List转Set:[1,2,3]

        // Set -> List
        List<Integer> numList = new ArrayList<>(numSet);
        System.out.println("Set转List: " + numList);

        // List -> Array
        Integer[] arr = numList.toArray(new Integer[0]);
        System.out.println("List转数组:" + Arrays.toString(arr));

        // Array -> List
        Integer[] array = {5, 6, 7};
        List<Integer> arrayList = new ArrayList<>(Arrays.asList(array));
        System.out.println("数组转List:" + arrayList);

        // =========================
        // 6. 集合常用操作
        // =========================
        List<Integer> nums2 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        // 反转
        Collections.reverse(nums2);
        System.out.println("反转:" + nums2);
        // 输出：反转:[4,3,2,1]

        // 交换
        Collections.swap(nums2, 0, 1);
        System.out.println("交换:" + nums2);

        // =========================
        // 7. 数组比较
        // =========================
        int[] a1 = {1, 2, 3};
        int[] a2 = {1, 2, 3};
        System.out.println("数组比较:" + Arrays.equals(a1, a2));
        // 输出：数组比较:true
        // 注意：a1.equals(a2) 比较的是地址，不是内容

        // =========================
        // 8. 面试坑：int[] 不能 lambda 自定义排序
        // =========================
        // int[] intArr = {3, 1, 2};
        // Arrays.sort(intArr, (a, b) -> b - a);   // 编译错误！
        // int[] 只能用 Arrays.sort(intArr) 全序升序
        // 需要自定义排序：先转 Integer[]（或用 List<Integer>）
        int[] intArr = {3, 1, 2};
        Integer[] boxed = Arrays.stream(intArr).boxed().toArray(Integer[]::new);
        Arrays.sort(boxed, Comparator.reverseOrder());
        System.out.println("int[]转Integer[]降序: " + Arrays.toString(boxed));
        // 输出：int[]转Integer[]降序: [3, 2, 1]
    }
}