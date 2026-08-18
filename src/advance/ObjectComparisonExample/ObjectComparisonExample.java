package advance.ObjectComparisonExample;

import java.util.*;

/**
 * 对象比较速查（Comparable / Comparator / Integer 缓存池）
 *
 * 索引：
 * 1. 最小知识 —— 三种比较方式：== / equals / compareTo
 * 2. 高频 API：== vs equals（Integer 缓存池陷阱）
 * 3. 高频 API：Comparable（自然排序，implements Comparable）
 * 4. 高频 API：Comparator（定制排序，lambda / 链式）
 * 5. 经典套路：多条件排序（thenComparing）
 * 6. 经典套路：自定义对象排序（TreeMap / 排序集合）
 * 7. 面试坑：Integer 缓存池 -128~127
 * 8. 面试坑：equals 与 compareTo 不一致
 * 9. 面试坑：字符串 == 陷阱（常量池）
 * 10. 面试坑：compareTo 返回 0 时 TreeSet/TreeMap 视作重复
 */
public class ObjectComparisonExample {
    public static void main(String[] args) {
        // =========================
        // 1. 最小知识
        // =========================
        // 三种比较方式，适用场景完全不同：
        // ==：比较引用地址（基本类型比较值）
        // equals：比较"内容是否相同"（逻辑相等）
        // compareTo：比较"大小关系"（排序用）
        // 记忆点：判断相等用 equals，判断大小用 compareTo，== 只用于基本类型

        // =========================
        // 2. == vs equals（Integer 缓存池陷阱）
        // =========================
        // -128 到 127 的 Integer 复用缓存对象
        Integer n1 = 127;
        Integer n2 = 127;
        System.out.println("127 == 127: " + (n1 == n2));
        // 输出：127 == 127: true（缓存池内，同一对象）

        Integer n3 = 128;
        Integer n4 = 128;
        System.out.println("128 == 128: " + (n3 == n4));
        // 输出：128 == 128: false（缓存池外，不同对象）
        System.out.println("128 equals 128: " + n3.equals(n4));
        // 输出：128 equals 128: true
        // 规则：包装类型比较一律用 equals（详见面试坑 7）

        // =========================
        // 3. Comparable（自然排序）
        // 类实现 Comparable 接口，定义"默认排序规则"
        // =========================
        class Student implements Comparable<Student> {
            String name;
            int score;

            Student(String name, int score) {
                this.name = name;
                this.score = score;
            }

            // 定义默认排序：按分数降序
            public int compareTo(Student other) {
                return other.score - this.score;   // 降序：this 大返回负
            }

            public String toString() {
                return name + ":" + score;
            }
        }

        List<Student> students = new ArrayList<>(Arrays.asList(
                new Student("Tom", 80),
                new Student("Jack", 95),
                new Student("Bob", 70)
        ));
        // 直接 sort 就用 Comparable 定义的自然顺序
        Collections.sort(students);
        System.out.println("Comparable自然排序: " + students);
        // 输出：Comparable自然排序: [Jack:95, Tom:80, Bob:70]（分数降序）

        // =========================
        // 4. Comparator（定制排序）
        // 不改变类本身，按需定义多种排序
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

        List<User> users = new ArrayList<>(Arrays.asList(
                new User("Tom", 20),
                new User("Jack", 18),
                new User("Bob", 25)
        ));

        // lambda 写法（最常用）
        users.sort((a, b) -> Integer.compare(a.age, b.age));
        System.out.println("Comparator年龄升序: " + users);
        // 输出：Comparator年龄升序: [Jack:18, Tom:20, Bob:25]

        // Comparator.comparingInt 简洁写法
        users.sort(Comparator.comparingInt(u -> u.age));
        System.out.println("comparingInt升序: " + users);
        // 输出：comparingInt升序: [Jack:18, Tom:20, Bob:25]

        // 降序：reversed()（注意：链式调用时泛型推断会退化，需显式类型）
        users.sort(Comparator.comparingInt((User u) -> u.age).reversed());
        System.out.println("age降序: " + users);
        // 输出：age降序: [Bob:25, Tom:20, Jack:18]

        // =========================
        // 5. 经典套路：多条件排序（thenComparing）
        // 先按年龄，再按名字，解决排序不稳定需求
        // =========================
        class Employee {
            String name;
            int age;
            double salary;

            Employee(String name, int age, double salary) {
                this.name = name;
                this.age = age;
                this.salary = salary;
            }

            public String toString() {
                return name + ":" + age + ":" + salary;
            }
        }

        List<Employee> employees = new ArrayList<>(Arrays.asList(
                new Employee("Tom", 30, 8000),
                new Employee("Jack", 25, 9000),
                new Employee("Bob", 25, 8500),
                new Employee("Alice", 30, 9500)
        ));
        // 先按年龄升序，相同年龄按薪资降序
        employees.sort(Comparator.comparingInt((Employee e) -> e.age)
                .thenComparing(Comparator.comparingDouble((Employee e) -> e.salary).reversed()));
        System.out.println("多条件排序: " + employees);
        // 输出：多条件排序: [Bob:25:8500, Jack:25:9000, Tom:30:8000, Alice:30:9500]
        // 记忆点：thenComparing 可以链式任意多级排序

        // =========================
        // 6. 经典套路：自定义对象做 TreeMap / TreeSet 的 key
        // =========================
        // TreeMap 默认按 key 的自然顺序（Comparable）排序
        class Item implements Comparable<Item> {
            String id;
            int priority;

            Item(String id, int priority) {
                this.id = id;
                this.priority = priority;
            }

            public int compareTo(Item o) {
                return Integer.compare(o.priority, this.priority);   // 优先级降序
            }

            public String toString() {
                return id + ":" + priority;
            }
        }

        TreeMap<Item, String> taskMap = new TreeMap<>();
        taskMap.put(new Item("task1", 3), "low");
        taskMap.put(new Item("task2", 10), "high");
        taskMap.put(new Item("task3", 7), "mid");
        System.out.println("TreeMap按Comparable排序: " + taskMap.keySet());
        // 输出：TreeMap按Comparable排序: [task2:10, task3:7, task1:3]

        // 或者用 Comparator 构造 TreeMap（不用改类）
        TreeMap<Item, String> cmpMap = new TreeMap<>(
                (a, b) -> Integer.compare(a.priority, b.priority));  // 升序
        cmpMap.put(new Item("task1", 3), "low");
        cmpMap.put(new Item("task2", 10), "high");
        System.out.println("TreeMap按Comparator排序: " + cmpMap.keySet());
        // 输出：TreeMap按Comparator排序: [task1:3, task2:10]

        // =========================
        // 7. 面试坑：Integer 缓存池详解
        // =========================
        // Integer.valueOf() 缓存 -128~127
        // 自动装箱 Integer x = 100 等价于 Integer.valueOf(100)，走缓存
        // 超出范围每次 new 新对象
        System.out.println("valueOf(100) == valueOf(100): " +
                (Integer.valueOf(100) == Integer.valueOf(100)));
        // 输出：valueOf(100) == valueOf(100): true
        System.out.println("valueOf(200) == valueOf(200): " +
                (Integer.valueOf(200) == Integer.valueOf(200)));
        // 输出：valueOf(200) == valueOf(200): false
        // 同样的陷阱存在于：Short(-128~127) / Byte / Character(0~127)
        // Long 也是 -128~127，Float/Double 没有缓存池
        // 审查点：一切包装类型比较相等用 equals

        // =========================
        // 8. 面试坑：equals 与 compareTo 不一致
        // =========================
        // 反例：这个类 equals 比 name，compareTo 比 age
        // 放进 TreeSet 时按 age 排，remove 时按 name 找，行为不一致
        class BadCompare {
            String name;
            int age;

            BadCompare(String name, int age) {
                this.name = name;
                this.age = age;
            }

            public boolean equals(Object o) {
                if (!(o instanceof BadCompare)) return false;
                return this.name.equals(((BadCompare) o).name);
            }

            public int hashCode() {
                return name.hashCode();
            }

            public int compareTo(BadCompare o) {  // 假设实现了 Comparable
                return Integer.compare(this.age, o.age);
            }
        }
        // 规范：equals 和 compareTo 的比较维度必须一致
        // 否则 HashSet 说"不相同"，TreeSet 说"相同"，行为无法预期

        // =========================
        // 9. 面试坑：字符串 == 陷阱（常量池）
        // =========================
        String s1 = "hello";
        String s2 = "hello";
        String s3 = new String("hello");
        System.out.println("字面量 == : " + (s1 == s2));
        // 输出：字面量 == : true（常量池复用）
        System.out.println("字面量 vs new == : " + (s1 == s3));
        // 输出：字面量 vs new == : false（new 强制新对象）
        System.out.println("字面量 vs new equals : " + s1.equals(s3));
        // 输出：字面量 vs new equals : true
        // 规则：字符串比较一律 equals，== 只在内置字面量对比时成立（容易误判）

        // =========================
        // 10. 面试坑：TreeSet / TreeMap 的 compareTo == 0 视作重复
        // =========================
        // 即使 equals 说"不同"，只要 compareTo 返回 0，TreeSet 就认为是重复元素
        // 例：按分数排序的对象，两个不同学生同分 -> TreeSet 只保留一个
        // 解决：实现 compareTo 时，主排序字段相同要追加次排序字段（保证返回非 0）
        // 例：this.score != o.score ? o.score - this.score : this.name.compareTo(o.name)
        // （见上面第 5 节 thenComparing 的思想）
    }
}