package basic.CollectionHelperExample;

import java.util.*;
import java.util.stream.Collectors;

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
        nums.sort((a, b) -> Integer.compare(b, a));
        System.out.println("降序:" + nums);
        // 输出：降序:[5, 3, 2, 1]

        // =========================
        // 6. List / Set / Array互转
        // =========================
        // List -> Set
        List<Integer> list = Arrays.asList(1, 2, 2, 3);
        Set<Integer> set = new HashSet<>(list);
        System.out.println("List转Set:" + set);
        // 输出：List转Set:[1, 2, 3]

        // Set -> List
        List<Integer> newList = new ArrayList<>(set);
        System.out.println("Set转List:" + newList);

        // List -> Array
        Integer[] array = newList.toArray(new Integer[0]);
        System.out.println("List转数组:" + Arrays.toString(array));

        // Array -> List
        Integer[] numsArray = {10, 20, 30};
        List<Integer> arrayToList = new ArrayList<>(Arrays.asList(numsArray));
        System.out.println("数组转List:" + arrayToList);

        // =========================
        // 7. 保序去重
        // =========================
        List<Integer> duplicate = Arrays.asList(3, 1, 2, 1, 3);
        Set<Integer> orderedSet = new LinkedHashSet<>(duplicate);
        System.out.println("保序去重:" + orderedSet);
        // 输出：保序去重:[3, 1, 2]

        // =========================
        // 8. Stream集合转换
        // Spring代码高频
        // =========================
        List<String> names = Arrays.asList("java", "spring", "redis");
        List<String> upper = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Stream转换:" + upper);
        // 输出：Stream转换:[JAVA, SPRING, REDIS]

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
