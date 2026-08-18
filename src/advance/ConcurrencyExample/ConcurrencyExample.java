package advance.ConcurrencyExample;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 并发集合与不可变集合速查（Spring 阅读 / AI 审查高频）
 *
 * 索引：
 * 1. 最小知识 —— HashMap 不是线程安全的
 * 2. 高频 API：ConcurrentHashMap（putIfAbsent / computeIfAbsent / merge）
 * 3. 高频 API：CopyOnWriteArrayList（读多写少）
 * 4. 高频 API：不可变集合（Collections.unmodifiableXxx / List.of）
 * 5. 经典套路：本地缓存（computeIfAbsent 一次性写入）
 * 6. 经典套路：防御性拷贝
 * 7. 面试坑：HashMap 并发下的问题（JDK7 死循环 / JDK8 数据丢失）
 * 8. 面试坑：普通 for 循环遍历时删除
 * 9. 面试坑：unmodifiable 只防修改引用，不防修改内容
 */
public class ConcurrencyExample {
    public static void main(String[] args) {
        // =========================
        // 1. 最小知识
        // =========================
        // HashMap：单线程专用，多线程读写会出现
        //   - JDK7：并发 put 扩容时头插法可能形成环形链表，get 死循环
        //   - JDK8：改成尾插，但并发 put 可能数据丢失、size 不准确
        // 多线程场景用 ConcurrentHashMap：
        //   - 分段锁/CAS，读不加锁，写部分加锁
        //   - 不允许 null key / null value
        // 其他线程安全集合：
        //   - CopyOnWriteArrayList：读多写少（写时复制整个数组）
        //   - Collections.synchronizedXXX：粗暴全锁，性能差，推荐前两者

        // =========================
        // 2. ConcurrentHashMap 常用 API
        // =========================
        ConcurrentHashMap<String, Integer> concurrent = new ConcurrentHashMap<>();
        concurrent.put("a", 1);
        concurrent.put("b", 2);

        // get / size / containsKey 和 HashMap 一样
        System.out.println("并发Map读取: " + concurrent.get("a"));
        // 输出：并发Map读取: 1

        // putIfAbsent：不存在才放，存在返回旧值（幂等写入，防重复初始化）
        Integer old1 = concurrent.putIfAbsent("a", 100);
        System.out.println("putIfAbsent已存在: " + old1 + ", 值未变: " + concurrent.get("a"));
        // 输出：putIfAbsent已存在: 1, 值未变: 1

        Integer old2 = concurrent.putIfAbsent("c", 3);
        System.out.println("putIfAbsent不存在: " + old2 + ", 值已写入: " + concurrent.get("c"));
        // 输出：putIfAbsent不存在: null, 值已写入: 3

        // computeIfAbsent：不存在才计算（原子操作，并发下只执行一次）
        ConcurrentHashMap<String, List<String>> cache = new ConcurrentHashMap<>();
        List<String> list = cache.computeIfAbsent("key1", k -> new ArrayList<>());
        list.add("hello");
        // 并发场景：多个线程同时 computeIfAbsent 同一个 key，只会执行一次构造函数
        System.out.println("computeIfAbsent: " + cache);
        // 输出：computeIfAbsent: {key1=[hello]}

        // merge：原子合并（计数场景）
        ConcurrentHashMap<String, Integer> counter = new ConcurrentHashMap<>();
        counter.merge("count", 1, Integer::sum);
        counter.merge("count", 1, Integer::sum);
        counter.merge("count", 1, Integer::sum);
        System.out.println("merge并发计数: " + counter);
        // 输出：merge并发计数: {count=3}

        // 注意：不允许 null
        // concurrent.put("d", null);   // 报错：NullPointerException

        // =========================
        // 3. CopyOnWriteArrayList（读多写少）
        // =========================
        // 原理：写的时候复制一份新数组，读写分离
        // 适用：配置列表、监听器列表（读频繁，写罕见）
        CopyOnWriteArrayList<String> cowList = new CopyOnWriteArrayList<>();
        cowList.add("A");
        cowList.add("B");
        System.out.println("CopyOnWriteArrayList: " + cowList);
        // 输出：CopyOnWriteArrayList: [A, B]
        // 好处：读的时候不需要加锁，也不会 ConcurrentModificationException
        // 代价：每次写都复制整个数组 O(n)，写多场景性能差

        // =========================
        // 4. 不可变集合（防御性编程基础）
        // =========================
        // Collections.unmodifiableXxx：把可变集合包装成只读视图
        List<String> mutable = new ArrayList<>(Arrays.asList("a", "b"));
        List<String> unmodifiable = Collections.unmodifiableList(mutable);
        System.out.println("不可变List: " + unmodifiable);
        // 输出：不可变List: [a, b]
        // unmodifiable.add("c");   // 报错：UnsupportedOperationException

        // 同样：unmodifiableMap / unmodifiableSet
        Map<String, Integer> mutableMap = new HashMap<>();
        mutableMap.put("k", 1);
        Map<String, Integer> unmodifiableMap = Collections.unmodifiableMap(mutableMap);
        // unmodifiableMap.put("k2", 2);   // 报错：UnsupportedOperationException

        // Java9+：直接创建不可变集合（更简洁）
        List<String> immutList = List.of("a", "b");
        Map<String, Integer> immutMap = Map.of("k", 1);
        Set<String> immutSet = Set.of("x", "y");
        // immutList.add("c");   // 报错：UnsupportedOperationException

        // =========================
        // 5. 经典套路：本地缓存（一次性初始化）
        // =========================
        // 场景：配置加载一次，之后只读
        ConcurrentHashMap<String, String> configCache = new ConcurrentHashMap<>();
        // 多线程同时 get 到空，同时 computeIfAbsent，构造函数只执行一次
        String cfg = configCache.computeIfAbsent("timeout", k -> loadFromDb(k));
        System.out.println("缓存取值: " + cfg);
        // 输出：缓存取值: timeout=5000（实际输出 loadFromDb 返回值）

        // =========================
        // 6. 经典套路：防御性拷贝
        // 不让外部拿到内部可变引用
        // =========================
        class SafeService {
            private final List<String> internal = new ArrayList<>();

            SafeService() {
                internal.add("data");
            }

            // 错误：直接返回内部引用，外部可以改内部数据
            // public List<String> getData() { return internal; }

            // 正确：返回拷贝或不可变视图
            public List<String> getDataSafe() {
                return new ArrayList<>(internal);
            }

            public List<String> getDataImmutable() {
                return Collections.unmodifiableList(internal);
            }
        }
        SafeService service = new SafeService();
        List<String> copy = service.getDataSafe();
        copy.add("hack");   // 只影响拷贝，不影响内部
        System.out.println("防御性拷贝后内部: " + service.getDataSafe());
        // 输出：防御性拷贝后内部: [data]

        // =========================
        // 7. 面试坑：HashMap 并发问题
        // =========================
        // JDK7：并发扩容，头插法形成环形链表，get 可能死循环（CPU 100%）
        // JDK8：改为尾插 + 红黑树，不会死循环，但并发 put 会覆盖丢数据
        //       两个线程同时 put 不同 key，可能其中一个丢失
        // 审查建议：共享的 Map 一律用 ConcurrentHashMap，不要用 HashMap + synchronized
        //          同步块包 HashMap 性能更差，且容易漏锁

        // =========================
        // 8. 面试坑：遍历时删除（普通集合 vs 并发集合）
        // =========================
        // 普通 List 遍历删除：ConcurrentModificationException
        List<String> normal = new ArrayList<>(Arrays.asList("a", "b", "c"));
        // for (String s : normal) {
        //     if (s.equals("b")) normal.remove(s);   // 报错：ConcurrentModificationException
        // }

        // CopyOnWriteArrayList 可以边遍历边删（因为遍历的是旧快照）
        CopyOnWriteArrayList<String> cow = new CopyOnWriteArrayList<>(Arrays.asList("a", "b", "c"));
        for (String s : cow) {
            if (s.equals("b")) cow.remove(s);
        }
        System.out.println("COW遍历删除后: " + cow);
        // 输出：COW遍历删除后: [a, c]

        // =========================
        // 9. 面试坑：unmodifiable 只防"改引用"，不防"改内容"
        // =========================
        List<StringBuilder> inner = new ArrayList<>();
        inner.add(new StringBuilder("abc"));
        List<StringBuilder> shield = Collections.unmodifiableList(inner);
        // shield.add(new StringBuilder("x"));   // 报错：UnsupportedOperationException
        shield.get(0).append("def");            // 不报错！改的是内部对象的内容
        System.out.println("不可变List内容被改: " + shield.get(0));
        // 输出：不可变List内容被改: abcdef
        // 审查注意：unmodifiable 只保证集合结构不变，元素本身可变时仍是"浅不可变"
        // 真正不可变：元素也要不可变（String / Integer / 自定义不可变类）

        // =========================
        // 10. 补充：Hashtable / Vector / Stack 为什么不推荐
        // =========================
        // - Hashtable：全方法加 synchronized，并发度低，被 ConcurrentHashMap 替代
        // - Vector：全方法加锁，性能差，被 ArrayList + Collections 替代
        // - Stack：继承 Vector，全锁，被 ArrayDeque 替代
        // 复习：src/basic 的 DequeExample 用的就是 ArrayDeque
    }

    // 模拟数据库加载
    static String loadFromDb(String key) {
        return key + "=5000";
    }
}