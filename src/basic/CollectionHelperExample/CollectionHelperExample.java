package basic.CollectionHelperExample;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Java 集合创建、转换、工具类、Stream 刷题速查
 *
 * ============================================================
 * 【一、集合创建】
 * ============================================================
 *
 * List  → 有序、可重复
 * Set   → 不重复
 * Map   → key-value
 *
 * 最常用：
 * new ArrayList<>()
 * new HashSet<>()
 * new HashMap<>()
 *
 * 快捷创建：
 * List.of(...)
 * Set.of(...)
 * Map.of(...)
 *
 * ============================================================
 * 【二、集合转换】
 * ============================================================
 *
 * Array  → List
 * List   → Array
 * List   → Set
 * Set    → List
 *
 * ============================================================
 * 【三、Collections 工具类】
 * ============================================================
 *
 * emptyList()
 * singletonList()
 * sort()
 * reverse()
 * swap()
 *
 * ============================================================
 * 【四、Stream 高频操作】
 * ============================================================
 *
 * filter()       → 过滤
 * map()          → 转换
 * distinct()     → 去重
 * sorted()       → 排序
 * collect()      → 收集
 * toMap()        → 转 Map
 * groupingBy()   → 分组
 *
 * 刷题重点：
 * filter + map + sorted + distinct + collect
 *
 * ============================================================
 * 【五、数组工具】
 * ============================================================
 *
 * Arrays.equals()     → 比较数组内容
 * Arrays.toString()   → 打印数组
 * Arrays.sort()       → 数组排序
 */
public class CollectionHelperExample {

    public static void main(String[] args) {

        // ========================================================
        // 1. 集合创建
        // ========================================================

        // ---------- 1.1 传统创建 ----------

        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Spring");

        Set<String> set = new HashSet<>();
        set.add("Java");
        set.add("Java"); // 重复元素不会被添加

        Map<String, Integer> map = new HashMap<>();
        map.put("age", 18);


        // ---------- 1.2 Java 9 快捷创建 ----------

        List<String> listOf = List.of("Java", "Spring", "Redis");
        Set<Integer> setOf = Set.of(1, 2, 3);
        Map<String, Object> mapOf = Map.of(
                "code", 200,
                "msg", "success"
        );

        System.out.println(listOf);
        System.out.println(setOf);
        System.out.println(mapOf);

        /*
         * List.of / Set.of / Map.of：
         *
         * ① 不允许 null
         * ② 不能增删改
         *
         * listOf.add("MySQL");
         * → UnsupportedOperationException
         *
         * List.of(null);
         * → NullPointerException
         *
         * Set.of(1, 1);
         * → IllegalArgumentException
         */


        // ========================================================
        // 2. Arrays.asList()
        // ========================================================

        String[] arr = {"A", "B", "C"};

        List<String> list2 = Arrays.asList(arr);

        System.out.println("Array → List: " + list2);

        // 可以修改元素
        list2.set(0, "X");

        // 但是不能增加 / 删除元素
        // list2.add("D");
        // list2.remove("B");

        /*
         * Arrays.asList()
         *
         * 核心：
         * 数组 ↔ List 的“固定长度视图”
         *
         * set()  → 可以
         * add()  → 不可以
         * remove() → 不可以
         *
         * 并且：
         *
         * list2.set(0, "X")
         * 会影响原数组 arr
         *
         * 因为 List 和数组共享底层数据。
         */


        // ========================================================
        // 3. 创建一个真正可增删的 List
        // ========================================================

        List<String> mutableList =
                new ArrayList<>(Arrays.asList("A", "B", "C"));

        mutableList.add("D");
        mutableList.remove("B");

        System.out.println("可修改 List: " + mutableList);


        // ========================================================
        // 4. Collections 工具类
        // ========================================================

        // ---------- 4.1 空集合 ----------

        List<String> empty = Collections.emptyList();

        // ---------- 4.2 单元素集合 ----------

        List<String> single = Collections.singletonList("Java");

        System.out.println("empty: " + empty);
        System.out.println("single: " + single);

        /*
         * emptyList()
         * singletonList()
         *
         * 都是不可修改集合。
         */


        // ---------- 4.3 排序 ----------

        List<Integer> nums =
                new ArrayList<>(Arrays.asList(3, 1, 5, 2));

        // 升序
        Collections.sort(nums);

        System.out.println("升序: " + nums);

        // 降序
        nums.sort(Comparator.reverseOrder());

        System.out.println("降序: " + nums);


        // ---------- 4.4 其他常用工具 ----------

        Collections.reverse(nums);  // 反转
        Collections.swap(nums, 0, 1); // 交换两个元素

        System.out.println("reverse: " + nums);


        // ========================================================
        // 5. Array → List
        // ========================================================

        Integer[] integerArray = {10, 20, 30};

        // 推荐：创建一个真正可修改的 List
        List<Integer> arrayToList =
                new ArrayList<>(Arrays.asList(integerArray));

        System.out.println("Array → List: " + arrayToList);


        // ========================================================
        // 6. List → Array
        // ========================================================

        // 推荐写法
        Integer[] listToArray =
                arrayToList.toArray(new Integer[0]);

        System.out.println(
                "List → Array: " + Arrays.toString(listToArray)
        );

        /*
         * toArray()
         *
         * 直接调用：
         *
         * Object[] arr = list.toArray();
         *
         * 返回 Object[]
         *
         * 如果需要 Integer[]：
         *
         * Integer[] arr =
         *     list.toArray(new Integer[0]);
         *
         * 所以不是“必须传 new Integer[0]”，
         * 而是：
         *
         * 【需要具体类型数组时，推荐传入数组类型】
         */


        // ========================================================
        // 7. List → Set
        // ========================================================

        List<Integer> duplicate =
                Arrays.asList(3, 1, 2, 1, 3);

        // HashSet：去重，但不保证遍历顺序
        Set<Integer> hashSet =
                new HashSet<>(duplicate);

        System.out.println("HashSet 去重: " + hashSet);


        // LinkedHashSet：去重 + 保持插入顺序
        Set<Integer> linkedHashSet =
                new LinkedHashSet<>(duplicate);

        System.out.println(
                "LinkedHashSet 去重: " + linkedHashSet
        );

        /*
         * 3, 1, 2, 1, 3
         *
         * LinkedHashSet
         * ↓
         * 3, 1, 2
         *
         * 刷题中：
         *
         * 【去重 + 保持原顺序】
         * → LinkedHashSet
         */


        // ========================================================
        // 8. Set → List
        // ========================================================

        List<Integer> setToList =
                new ArrayList<>(linkedHashSet);

        System.out.println("Set → List: " + setToList);


        // ========================================================
        // 9. Stream：List → List
        // ========================================================

        List<String> names =
                Arrays.asList(
                        "java",
                        "spring",
                        "redis",
                        "boot",
                        "cloud"
                );


        // ---------- 9.1 filter：过滤 ----------

        List<String> filtered =
                names.stream()
                        .filter(s -> s.length() > 4)
                        .collect(Collectors.toList());

        System.out.println("filter: " + filtered);

        /*
         * 原数据：
         *
         * java
         * spring
         * redis
         * boot
         * cloud
         *
         * length > 4
         * ↓
         * spring
         * redis
         * cloud
         */


        // ---------- 9.2 map：转换 ----------

        List<String> upper =
                names.stream()
                        .map(String::toUpperCase)
                        .collect(Collectors.toList());

        System.out.println("map: " + upper);

        /*
         * map 的核心：
         *
         * 一个元素
         * ↓
         * 转换成另一个元素
         *
         * "java"
         * ↓
         * "JAVA"
         */


        // ---------- 9.3 distinct：去重 ----------

        List<Integer> numbers =
                Arrays.asList(1, 2, 2, 3, 3, 3);

        List<Integer> distinct =
                numbers.stream()
                        .distinct()
                        .collect(Collectors.toList());

        System.out.println("distinct: " + distinct);


        // ---------- 9.4 sorted：排序 ----------

        List<String> sorted =
                names.stream()
                        .sorted()
                        .collect(Collectors.toList());

        System.out.println("默认排序: " + sorted);


        // 按字符串长度排序
        List<String> sortedByLength =
                names.stream()
                        .sorted(
                                Comparator.comparingInt(String::length)
                        )
                        .collect(Collectors.toList());

        System.out.println(
                "按长度排序: " + sortedByLength
        );


        // ========================================================
        // 10. Stream：List → Set
        // ========================================================

        Set<String> toSet =
                names.stream()
                        .filter(s -> s.contains("a"))
                        .collect(Collectors.toSet());

        System.out.println("Stream → Set: " + toSet);


        // ========================================================
        // 11. Stream：List → Map
        // ========================================================

        Map<Integer, String> toMap =
                names.stream()
                        .collect(
                                Collectors.toMap(
                                        String::length,
                                        s -> s,
                                        (oldValue, newValue) ->
                                                oldValue + "," + newValue
                                )
                        );

        System.out.println("Stream → Map: " + toMap);

        /*
         * toMap：
         *
         * Collectors.toMap(
         *     key生成规则,
         *     value生成规则,
         *     key冲突处理规则
         * )
         *
         * 例如：
         *
         * "java"   → key = 4
         * "boot"   → key = 4
         *
         * key 重复！
         *
         * 所以需要：
         *
         * (oldValue, newValue) -> ...
         *
         * 否则：
         *
         * IllegalStateException
         */


        // ========================================================
        // 12. groupingBy：分组
        // ========================================================

        Map<Integer, List<String>> grouped =
                names.stream()
                        .collect(
                                Collectors.groupingBy(
                                        String::length
                                )
                        );

        System.out.println("分组: " + grouped);

        /*
         * groupingBy
         *
         * 本质：
         *
         * key       → 分组条件
         * value     → 这一组的数据
         *
         * 例如：
         *
         * 4 → [java, boot]
         * 5 → [spring, cloud]
         * 6 → [redis]
         */


        // ========================================================
        // 13. groupingBy + counting：分组统计
        // ========================================================

        Map<Integer, Long> countByLength =
                names.stream()
                        .collect(
                                Collectors.groupingBy(
                                        String::length,
                                        Collectors.counting()
                                )
                        );

        System.out.println(
                "分组统计: " + countByLength
        );


        // ========================================================
        // 14. groupingBy + mapping
        // ========================================================

        Map<Integer, List<String>> upperByLength =
                names.stream()
                        .collect(
                                Collectors.groupingBy(
                                        String::length,
                                        Collectors.mapping(
                                                String::toUpperCase,
                                                Collectors.toList()
                                        )
                                )
                        );

        System.out.println(
                "分组 + 转换: " + upperByLength
        );


        // ========================================================
        // 15. int[] → List<Integer>
        // ========================================================

        int[] primitiveArray = {4, 5, 6};

        List<Integer> integerList =
                Arrays.stream(primitiveArray)
                        .boxed()
                        .collect(Collectors.toList());

        System.out.println(
                "int[] → List<Integer>: " + integerList
        );

        /*
         * 重点：
         *
         * int[]
         * ↓
         * IntStream
         * ↓
         * boxed()
         * ↓
         * Stream<Integer>
         * ↓
         * collect()
         * ↓
         * List<Integer>
         */


        // ========================================================
        // 16. List<Integer> → int[]
        // ========================================================

        int[] primitiveArray2 =
                integerList.stream()
                        .mapToInt(Integer::intValue)
                        .toArray();

        System.out.println(
                "List<Integer> → int[]: "
                        + Arrays.toString(primitiveArray2)
        );


        // ========================================================
        // 17. 数组工具类 Arrays
        // ========================================================

        int[] a1 = {1, 2, 3};
        int[] a2 = {1, 2, 3};

        // 比较数组内容
        System.out.println(
                "Arrays.equals: "
                        + Arrays.equals(a1, a2)
        );

        // 数组转字符串
        System.out.println(
                "Arrays.toString: "
                        + Arrays.toString(a1)
        );

        // 数组排序
        Arrays.sort(a1);

        /*
         * 注意：
         *
         * a1.equals(a2)
         * → 比较两个数组对象
         * → 不是比较数组内容
         *
         * Arrays.equals(a1, a2)
         * → 比较数组内容
         */


        // ========================================================
        // 18. 最常用 Stream 组合
        // ========================================================

        List<String> result =
                names.stream()

                        // ① 过滤
                        .filter(s -> s.length() > 4)

                        // ② 转换
                        .map(String::toUpperCase)

                        // ③ 排序
                        .sorted()

                        // ④ 收集
                        .collect(Collectors.toList());

        System.out.println("Stream组合: " + result);


        // ========================================================
        // 19. 刷题最应该记住的模板
        // ========================================================

        /*
         * ================================
         * ① List 创建
         * ================================
         *
         * List<Integer> list = new ArrayList<>();
         *
         *
         * ================================
         * ② List → Set 去重
         * ================================
         *
         * Set<Integer> set = new HashSet<>(list);
         *
         *
         * ================================
         * ③ List → Set 保序去重
         * ================================
         *
         * Set<Integer> set =
         *     new LinkedHashSet<>(list);
         *
         *
         * ================================
         * ④ Array → List
         * ================================
         *
         * List<Integer> list =
         *     new ArrayList<>(Arrays.asList(array));
         *
         *
         * ================================
         * ⑤ List → Array
         * ================================
         *
         * Integer[] array =
         *     list.toArray(new Integer[0]);
         *
         *
         * ================================
         * ⑥ List → int[]
         * ================================
         *
         * int[] array =
         *     list.stream()
         *         .mapToInt(Integer::intValue)
         *         .toArray();
         *
         *
         * ================================
         * ⑦ int[] → List<Integer>
         * ================================
         *
         * List<Integer> list =
         *     Arrays.stream(array)
         *         .boxed()
         *         .collect(Collectors.toList());
         *
         *
         * ================================
         * ⑧ Stream 过滤
         * ================================
         *
         * list.stream()
         *     .filter(x -> 条件)
         *     .collect(Collectors.toList());
         *
         *
         * ================================
         * ⑨ Stream 转换
         * ================================
         *
         * list.stream()
         *     .map(x -> 转换)
         *     .collect(Collectors.toList());
         *
         *
         * ================================
         * ⑩ Stream 去重
         * ================================
         *
         * list.stream()
         *     .distinct()
         *     .collect(Collectors.toList());
         *
         *
         * ================================
         * ⑪ Stream 排序
         * ================================
         *
         * list.stream()
         *     .sorted()
         *     .collect(Collectors.toList());
         *
         *
         * ================================
         * ⑫ Stream 分组
         * ================================
         *
         * list.stream()
         *     .collect(
         *         Collectors.groupingBy(x -> 条件)
         *     );
         */
    }
}