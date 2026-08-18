package basic.HashMapExample;

import java.util.*;

/**
 * HashMap 刷题速查
 *
 * 刷题最小必要知识：
 * - 键值对存储，key 唯一，value 可重复
 * - 平均 O(1) 查找 / 插入 / 删除（最坏 O(n)，极端哈希冲突）
 * - 无序：遍历顺序不保证，与插入顺序无关
 * - 允许一个 null key 和多个 null value
 * - 刷题统一用 HashMap，需要保序用 LinkedHashMap
 *
 * 索引：
 * 1. 高频 API：创建与增删改查（put / get / getOrDefault / remove / containsKey）
 * 2. 高频 API：遍历（entrySet / keySet / values）
 * 3. 高频 API：merge / computeIfAbsent
 * 4. 经典套路：计数（频率统计）
 * 5. 经典套路：两数之和（边查边存）
 * 6. 经典套路：记录已见（找重复并记录位置）
 * 7. 经典套路：分组统计（key 相同归类）
 * 8. 经典套路：按 value 排序（TopK / 求最值）
 * 9. 面试坑：get 返回 null 的歧义
 * 10. 面试坑：自动拆箱 NPE
 * 11. 面试坑：遍历时修改结构（ConcurrentModificationException）
 * 12. 面试坑：可变对象做 key / 自定义 key 重写 equals + hashCode
 * 13. 面试坑：HashMap 无序，用 LinkedHashMap 保序
 */
public class HashMapExample {
    public static void main(String[] args) {
        // =========================
        // 高频 API 1. 创建与增删改查
        // =========================
        Map<String, Integer> map = new HashMap<>();
        // 添加 / 修改（key 已存在则覆盖 value）
        map.put("apple", 3);
        map.put("banana", 2);
        map.put("apple", 5);              // 覆盖，value 变为 5
        System.out.println("put后: " + map);
        // 输出：put后: {banana=2, apple=5}

        // 获取：key 不存在返回 null（详见面试坑1）
        Integer v = map.get("orange");
        System.out.println("不存在的key: " + v);
        // 输出：不存在的key: null

        // 获取：不存在给默认值（计数最高频）
        int cnt = map.getOrDefault("orange", 0);
        System.out.println("getOrDefault: " + cnt);
        // 输出：getOrDefault: 0

        // 删除：返回被删的 value，不存在返回 null
        Integer removed = map.remove("banana");
        System.out.println("移除: " + removed + ", 剩余: " + map);
        // 输出：移除: 2, 剩余: {apple=5}

        // 判断与大小
        System.out.println("含key banana: " + map.containsKey("banana"));
        System.out.println("含value 5: " + map.containsValue(5));
        System.out.println("大小: " + map.size() + ", 空: " + map.isEmpty());
        // 输出：
        // 含key banana: false
        // 含value 5: true
        // 大小: 1, 空: false

        // =========================
        // 高频 API 2. 遍历
        // =========================
        Map<String, Integer> countMap = new HashMap<>();
        countMap.put("apple", 3);
        countMap.put("banana", 2);
        countMap.put("orange", 1);

        // key + value（最常用）
        for (Map.Entry<String, Integer> entry : countMap.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
        // 输出：
        // banana=2
        // apple=3
        // orange=1
        // 注意：HashMap 无序，实际输出顺序可能不同

        // 只遍历 key
        for (String key : countMap.keySet()) {
            System.out.println("key=" + key);
        }

        // 只遍历 value
        for (Integer val : countMap.values()) {
            System.out.println("value=" + val);
        }

        // =========================
        // 高频 API 3. 合并与条件写入
        // =========================
        // merge：不存在用初始值，存在则用函数合并（计数更简洁）
        Map<String, Integer> mergeMap = new HashMap<>();
        String[] words = {"a", "b", "a"};
        for (String w : words) {
            mergeMap.merge(w, 1, Integer::sum);
        }
        System.out.println("merge计数: " + mergeMap);
        // 输出：merge计数: {a=2, b=1}

        // computeIfAbsent：key 不存在才计算写入（分组 / 缓存场景）
        Map<String, List<Integer>> groups = new HashMap<>();
        groups.computeIfAbsent("even", k -> new ArrayList<>()).add(2);
        groups.computeIfAbsent("even", k -> new ArrayList<>()).add(4);
        System.out.println("computeIfAbsent分组: " + groups);
        // 输出：computeIfAbsent分组: {even=[2, 4]}

        // =========================
        // 经典套路 1. 计数：频率统计
        // =========================
        String[] wordList = {"apple", "banana", "apple", "orange", "banana", "apple"};
        Map<String, Integer> freq = new HashMap<>();
        for (String word : wordList) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        System.out.println("词频统计: " + freq);
        // 输出：词频统计: {orange=1, banana=2, apple=3}

        // =========================
        // 经典套路 2. 两数之和：数字 -> 下标
        // 一次遍历，边查边存
        // =========================
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (indexMap.containsKey(need)) {
                System.out.println("两数之和下标: " + indexMap.get(need) + "," + i);
            }
            indexMap.put(nums[i], i);
        }
        // 输出：两数之和下标: 0,1
        // 技巧：先查再存，避免同一个元素被使用两次

        // =========================
        // 经典套路 3. 记录已见：找重复并记录位置
        // Map 相比 Set 能多存一份附加信息
        // =========================
        int[] arr = {1, 3, 2, 3, 4};
        Map<Integer, Integer> firstPos = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (firstPos.containsKey(arr[i])) {
                System.out.println("重复元素 " + arr[i] + " 首次出现在 " + firstPos.get(arr[i]));
                break;
            }
            firstPos.put(arr[i], i);
        }
        // 输出：重复元素 3 首次出现在 1

        // =========================
        // 经典套路 4. 分组统计（key 相同归类）
        // =========================
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        Map<String, List<String>> groupMap = new HashMap<>();
        for (String s : strs) {
            char[] cs = s.toCharArray();
            Arrays.sort(cs);
            String sorted = new String(cs);       // 排序后的字符串作为 key
            groupMap.computeIfAbsent(sorted, k -> new ArrayList<>()).add(s);
        }
        System.out.println("字母异位词分组: " + new ArrayList<>(groupMap.values()));
        // 输出：字母异位词分组: [[tan, nat], [bat], [eat, tea, ate]]

        // =========================
        // 经典套路 5. 按 value 排序（TopK / 求最值场景）
        // =========================
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(freq.entrySet());
        entryList.sort((a, b) -> b.getValue() - a.getValue());   // 按词频降序
        System.out.println("按value降序: " + entryList);
        // 输出：按value降序: [apple=3, banana=2, orange=1]

        // =========================
        // 面试坑 1. get 返回 null 的歧义
        // key 不存在 与 value 本身为 null 无法区分
        // =========================
        Map<String, Integer> trap = new HashMap<>();
        trap.put("k", null);
        Integer a1 = trap.get("k");         // null（value 就是 null）
        Integer a2 = trap.get("notExist");  // null（key 不存在）
        System.out.println("两个null: " + a1 + " " + a2);
        // 输出：两个null: null null
        // 需要区分时用 containsKey，或避免存 null value

        // =========================
        // 面试坑 2. 自动拆箱 NPE
        // =========================
        // Map<String, Integer> npeMap = new HashMap<>();
        // npeMap.put("x", 1);
        // int n = npeMap.get("y");          // key 不存在 -> null -> 拆箱 NPE
        // 正确：int n = npeMap.getOrDefault("y", 0);

        // =========================
        // 面试坑 3. 遍历时修改结构
        // ConcurrentModificationException
        // =========================
        Map<String, Integer> cMap = new HashMap<>();
        cMap.put("a", 1);
        cMap.put("b", 2);
        // 错误：边遍历边删除
        // for (String key : cMap.keySet()) {
        //     if (key.equals("a")) cMap.remove(key);   // 抛异常
        // }
        // 正确：Iterator.remove() 或 removeIf()
        cMap.keySet().removeIf(key -> key.equals("a"));
        System.out.println("安全删除后: " + cMap);
        // 输出：安全删除后: {b=2}

        // =========================
        // 面试坑 4. 可变对象做 key 的哈希变化
        // =========================
        // 若用可变对象作 key，修改其内容后 hashCode 改变，
        // 已放入的条目无法再通过 get 找到（hash 定位到别的桶）
        // 刷题建议：一律用 String / Integer / Long 等不可变类型作 key

        // =========================
        // 面试坑 5. HashMap 无序
        // 需要保持插入顺序用 LinkedHashMap
        // =========================
        Map<String, Integer> linked = new LinkedHashMap<>();
        linked.put("one", 1);
        linked.put("two", 2);
        linked.put("three", 3);
        System.out.println("LinkedHashMap保序: " + linked);
        // 输出：LinkedHashMap保序: {one=1, two=2, three=3}

        // =========================
        // 面试坑 6. 自定义对象作 key 必须重写 equals + hashCode
        // 否则两个内容相同的对象会被当作不同 key
        // =========================
    }
}