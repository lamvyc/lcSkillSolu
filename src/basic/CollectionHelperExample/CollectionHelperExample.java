package basic.CollectionHelperExample;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 集合创建与工具类 刷题速查
 *
 * 索引：
 * 1. 传统方式创建（ArrayList / HashMap / HashSet）
 * 2. Java9 快捷创建（List.of / Set.of / Map.of，不可修改）
 * 3. Arrays.asList（数组转List，固定长度）
 * 4. Collections 工具（emptyList / singletonList / sort / reverse / swap）
 * 5. 排序（Collections.sort / list.sort）
 * 6. 集合转换
 *    - Array ↔ List
 *    - List ↔ Set
 *    - Set ↔ List
 *    - Stream 转换
 * 7. 保序去重（LinkedHashSet）
 * 8. Stream 处理（Spring高频）
 *    - filter() 过滤
 *    - map() 转换
 *    - sorted() 排序
 *    - collect() 收集
 *    - groupingBy() 分组
 * 9. 数组比较（Arrays.equals）
 */
public class CollectionHelperExample {
    public static void main(String[] args) {
        // =========================
        // 1. 集合创建方式
        // =========================
        // 传统方式
        List<String> list1 = new ArrayList<>();
        list1.add("Java");
        list1.add("Spring");

        Map<String, Integer> map1 = new HashMap<>();
        map1.put("age", 18);

        Set<String> set1 = new HashSet<>();
        set1.add("A");

        // =========================
        // 2. Java9快捷创建
        // List.of / Set.of / Map.of
        // 注意：不可修改，不允许null
        // =========================
        List<String> list2 = List.of("Java", "Spring", "Redis");
        System.out.println("List.of: " + list2);
        // 输出：List.of: [Java, Spring, Redis]
        // list2.add("MySQL");
        // 报错：UnsupportedOperationException

        Set<Integer> set2 = Set.of(1, 2, 3);
        System.out.println("Set.of: " + set2);
        // 输出：Set.of: [1, 2, 3]

        Map<String, Object> map2 = Map.of("code", 200, "msg", "success");
        System.out.println("Map.of: " + map2);
        // 输出：Map.of: {code=200, msg=success}

        // =========================
        // 3. Arrays.asList()
        // 数组转List
        // 注意：固定长度
        // =========================
        String[] arr = {"A", "B", "C"};
        List<String> list3 = Arrays.asList(arr);
        System.out.println("Arrays.asList: " + list3);
        // 输出：Arrays.asList: [A, B, C]

        // 可以修改元素
        list3.set(0, "X");
        System.out.println(list3);
        // 输出：[X, B, C]

        // 不可以增删
        // list3.add("D");
        // 报错：UnsupportedOperationException

        // =========================
        // 4. Collections工具类
        // =========================
        List<String> empty = Collections.emptyList();
        List<String> single = Collections.singletonList("Java");
        System.out.println("空集合:" + empty);
        // 输出：空集合:[]
        System.out.println("单元素集合:" + single);
        // 输出：单元素集合:[Java]

        // =========================
        // 5. List排序
        // =========================
        List<Integer> nums = new ArrayList<>(Arrays.asList(3, 1, 5, 2));
        // 升序
        Collections.sort(nums);
        System.out.println("升序:" + nums);
        // 输出：升序:[1, 2, 3, 5]

        // 降序
        nums.sort(Comparator.reverseOrder());
        System.out.println("降序:" + nums);
        // 输出：降序:[5, 3, 2, 1]

        // =========================
        // 6. 集合转换
        // 6.1 Array ↔ List
        // =========================
        // Array -> List
        Integer[] intArray = {10, 20, 30};
        List<Integer> arrayToList = new ArrayList<>(Arrays.asList(intArray));
        System.out.println("Array转List:" + arrayToList);
        // 输出：Array转List:[10, 20, 30]

        // List -> Array（必须传 new Integer[0]，否则强转失败）
        Integer[] listToArray = arrayToList.toArray(new Integer[0]);
        System.out.println("List转Array:" + Arrays.toString(listToArray));
        // 输出：List转Array:[10, 20, 30]

        // =========================
        // 6.2 List ↔ Set（HashSet 无序去重 / LinkedHashSet 保序去重）
        // =========================
        List<Integer> list = Arrays.asList(1, 2, 2, 3, 3);
        // List -> Set
        Set<Integer> listToSet = new HashSet<>(list);
        System.out.println("List转Set（无序）:" + listToSet);
        // 输出：List转Set（无序）:[1, 2, 3]
        // 需要保序：new LinkedHashSet<>(list)
        Set<Integer> orderedSet = new LinkedHashSet<>(list);
        System.out.println("List转Set（保序）:" + orderedSet);
        // 输出：List转Set（保序）:[1, 2, 3]

        // =========================
        // 6.3 Set ↔ List
        // =========================
        // Set -> List
        List<Integer> setToList = new ArrayList<>(listToSet);
        System.out.println("Set转List:" + setToList);
        // 输出：Set转List:[1, 2, 3]

        // =========================
        // 6.4 Stream 转换（一行搞定 数组/集合 互转）
        // =========================
        // int[] -> List<Integer>（Stream 处理基本类型数组的关键）
        int[] primitiveArr = {4, 5, 6};
        List<Integer> ints = Arrays.stream(primitiveArr)
                .boxed()
                .collect(Collectors.toList());
        System.out.println("int[]转List:" + ints);
        // 输出：int[]转List:[4, 5, 6]

        // List<Integer> -> int[]
        int[] backToArr = ints.stream().mapToInt(Integer::intValue).toArray();
        System.out.println("List转int[]:" + Arrays.toString(backToArr));
        // 输出：List转int[]:[4, 5, 6]

        // =========================
        // 7. 保序去重
        // =========================
        List<Integer> duplicate = Arrays.asList(3, 1, 2, 1, 3);
        Set<Integer> dedup = new LinkedHashSet<>(duplicate);
        System.out.println("保序去重:" + dedup);
        // 输出：保序去重:[3, 1, 2]

        // 也可以用 Stream 的 distinct()（等价的另一种写法）
        List<Integer> streamDedup = duplicate.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Stream去重:" + streamDedup);
        // 输出：Stream去重:[3, 1, 2]

        // =========================
        // 8. Stream 处理（Spring高频）
        // =========================
        List<String> names = Arrays.asList("java", "spring", "redis", "boot", "cloud");

        // 8.1 filter()：按条件过滤
        List<String> filtered = names.stream()
                .filter(s -> s.length() > 4)
                .collect(Collectors.toList());
        System.out.println("filter:" + filtered);
        // 输出：filter:[spring, redis, cloud]

        // 8.2 map()：转换每个元素
        List<String> upper = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("map:" + upper);
        // 输出：map:[JAVA, SPRING, REDIS, BOOT, CLOUD]

        // 8.3 sorted()：排序（默认字典序 / 自定义）
        List<String> sortedNames = names.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("sorted默认:" + sortedNames);
        // 输出：sorted默认:[boot, cloud, java, redis, spring]

        // 按长度排序（升序）
        List<String> sortedByLen = names.stream()
                .sorted(Comparator.comparingInt(String::length))
                .collect(Collectors.toList());
        System.out.println("sorted按长度:" + sortedByLen);
        // 输出：sorted按长度:[java, boot, redis, cloud, spring]

        // 8.4 collect()：收集到各种容器
        // 收集到 List / Set / Map
        Set<String> toSet = names.stream()
                .filter(s -> s.contains("a"))
                .collect(Collectors.toSet());
        System.out.println("collect到Set:" + toSet);
        // 输出：collect到Set:[java, spring]（无序）

        // 收集到 Map（key -> value，注意 key 重复会抛异常，需用 merge 处理）
        Map<Integer, String> toMap = names.stream()
                .collect(Collectors.toMap(String::length,
                        s -> s,
                        (oldVal, newVal) -> oldVal + "," + newVal));
        System.out.println("collect到Map:" + toMap);
        // 输出：collect到Map:{4=boot,java, 5=cloud,spring, 6=redis}
        // 注意：toMap 的第三个参数是 key 冲突合并函数，否则 key 重复直接抛 IllegalStateException

        // 8.5 groupingBy()：分组统计（Spring 服务层高频）
        // 按字符串长度分组
        Map<Integer, List<String>> byLength = names.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("groupingBy分组:" + byLength);
        // 输出：groupingBy分组:{4=[java, boot], 5=[spring, cloud], 6=[redis]}

        // 分组 + 计数（groupingBy + counting）
        Map<Integer, Long> countByLength = names.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println("分组计数:" + countByLength);
        // 输出：分组计数:{4=2, 5=2, 6=1}

        // 分组 + 收集（groupingBy + mapping）
        Map<Integer, List<String>> upperByLength = names.stream()
                .collect(Collectors.groupingBy(String::length,
                        Collectors.mapping(String::toUpperCase, Collectors.toList())));
        System.out.println("分组+映射:" + upperByLength);
        // 输出：分组+映射:{4=[JAVA, BOOT], 5=[SPRING, CLOUD], 6=[REDIS]}

        // =========================
        // 9. 数组比较
        // =========================
        int[] a1 = {1, 2, 3};
        int[] a2 = {1, 2, 3};
        System.out.println("数组比较:" + Arrays.equals(a1, a2));
        // 输出：数组比较:true
        // 注意：a1.equals(a2) 比较地址，不比较内容
    }
}