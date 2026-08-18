package advance.StreamAdvanced;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Stream 进阶操作速查（Spring 阅读高频）
 *
 * 索引：
 * 1. 最小知识 —— Stream 是惰性求值，中间操作不执行直到遇到终端操作
 * 2. 高频 API：findFirst / findAny（取一个）
 * 3. 高频 API：match 系列（anyMatch / allMatch / noneMatch）
 * 4. 高频 API：reduce（聚合）
 * 5. 高频 API：flatMap（扁平化）
 * 6. 高频 API：limit / skip（分页截断）
 * 7. 经典套路：提取 ID 列表（map + collect）
 * 8. 经典套路：分组转 Map（toMap）
 * 9. 经典套路：合计 / 平均（sum / average）
 * 10. 面试坑：Stream 不能重复使用
 * 11. 面试坑：无限流 / 并行流谨慎使用
 * 12. 面试坑：toMap key 重复抛异常
 */
public class StreamAdvanced {
    public static void main(String[] args) {
        class User {
            String name;
            int age;
            List<String> tags;

            User(String name, int age, List<String> tags) {
                this.name = name;
                this.age = age;
                this.tags = tags;
            }

            public String getName() { return name; }
            public int getAge() { return age; }
            public List<String> getTags() { return tags; }

            public String toString() {
                return name + ":" + age;
            }
        }

        List<User> users = Arrays.asList(
                new User("Tom", 20, Arrays.asList("java", "spring")),
                new User("Jack", 25, Arrays.asList("python", "java")),
                new User("Bob", 18, Arrays.asList("go", "docker")),
                new User("Alice", 30, Arrays.asList("java", "kubernetes"))
        );

        // =========================
        // 1. 最小知识
        // =========================
        // Stream 流程：数据源 -> 中间操作（惰性）-> 终端操作（触发执行）
        // 中间操作：filter / map / sorted / distinct / limit / skip / flatMap
        // 终端操作：collect / forEach / count / reduce / anyMatch / findFirst
        // 没有终端操作，中间操作不会真的执行（惰性）
        // Spring 阅读最常看到的模式：
        // list.stream().map(User::getId).collect(Collectors.toList());

        // =========================
        // 2. findFirst / findAny（取一个）
        // =========================
        // findFirst：返回 Optional，取第一个匹配项（并行流时保证顺序）
        Optional<User> firstOver25 = users.stream()
                .filter(u -> u.getAge() > 25)
                .findFirst();
        System.out.println("第一个大于25岁: " + firstOver25.orElse(null));
        // 输出：第一个大于25岁: Alice:30

        // findAny：返回任一个（并行流性能更好，不保证是第一个）
        Optional<User> anyOver18 = users.parallelStream()
                .filter(u -> u.getAge() > 18)
                .findAny();
        System.out.println("任意一个大于18岁: " + anyOver18.orElse(null));
        // 输出：任意一个大于18岁: Tom:20（并行流顺序不固定）

        // =========================
        // 3. match 系列（判断类，比 filter+size 更地道）
        // =========================
        // anyMatch：只要有一个满足 -> true
        boolean hasJava = users.stream()
                .anyMatch(u -> u.getTags().contains("java"));
        System.out.println("有人会java: " + hasJava);
        // 输出：有人会java: true

        // allMatch：全部满足 -> true
        boolean allOver18 = users.stream()
                .allMatch(u -> u.getAge() > 18);
        System.out.println("全部大于18: " + allOver18);
        // 输出：全部大于18: false（Bob 18 岁不满足 >18）

        // noneMatch：全部不满足 -> true
        boolean noneOver100 = users.stream()
                .noneMatch(u -> u.getAge() > 100);
        System.out.println("没有人大于100: " + noneOver100);
        // 输出：没有人大于100: true

        // 对比：传统写法 filter(...).count() > 0 不如 anyMatch 简洁
        // 注意：match 系列是短路操作，找到结果就停止

        // =========================
        // 4. reduce（聚合：求和 / 拼接 / 求最值）
        // =========================
        // 求和 - 方式1：map + reduce
        int totalAge = users.stream()
                .map(User::getAge)
                .reduce(0, Integer::sum);
        System.out.println("年龄合计: " + totalAge);
        // 输出：年龄合计: 93

        // 求和 - 方式2：mapToInt + sum（更常用，避免装箱）
        int totalAge2 = users.stream()
                .mapToInt(User::getAge)
                .sum();
        System.out.println("年龄合计2: " + totalAge2);
        // 输出：年龄合计2: 93

        // 字符串拼接
        String names = users.stream()
                .map(User::getName)
                .reduce("", (a1, b1) -> a1 + ", " + b1);
        System.out.println("名字拼接: " + names);
        // 输出：名字拼接: , Tom, Jack, Bob, Alice
        // 实际更推荐 Collectors.joining：
        String joined = users.stream()
                .map(User::getName)
                .collect(Collectors.joining(", "));
        System.out.println("joining拼接: " + joined);
        // 输出：joining拼接: Tom, Jack, Bob, Alice

        // 求最大年龄
        int maxAge = users.stream()
                .mapToInt(User::getAge)
                .max()
                .orElse(0);
        System.out.println("最大年龄: " + maxAge);
        // 输出：最大年龄: 30

        // =========================
        // 5. flatMap（扁平化：把嵌套集合拍平）
        // Spring 里查多对多关系时常见
        // =========================
        // 场景1：List<List<Integer>> 拍平
        List<List<Integer>> nested = Arrays.asList(
                Arrays.asList(1, 2), Arrays.asList(3, 4));
        List<Integer> flat = nested.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println("flatMap拍平: " + flat);
        // 输出：flatMap拍平: [1, 2, 3, 4]

        // 场景2：每个 User 的 tags 集合，汇总所有 tag（去重）
        Set<String> allTags = users.stream()
                .flatMap(u -> u.getTags().stream())
                .collect(Collectors.toSet());
        System.out.println("所有技能标签: " + allTags);
        // 输出：所有技能标签: [java, docker, spring, kubernetes, python, go]（无序）
        // 记忆点：flatMap 用于"每个元素本身是集合"的展开

        // =========================
        // 6. limit / skip（分页截断）
        // =========================
        // 跳过前2个，取3个
        List<User> page = users.stream()
                .skip(1)
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("skip+limit: " + page);
        // 输出：skip+limit: [Jack:25, Bob:18, Alice:30]

        // 取前2个
        List<User> first2 = users.stream()
                .limit(2)
                .collect(Collectors.toList());
        System.out.println("limit2: " + first2);
        // 输出：limit2: [Tom:20, Jack:25]

        // 分页通用模式：skip(page * size).limit(size)

        // =========================
        // 7. 经典套路：提取 ID 列表（后端最常写的一行）
        // =========================
        // 等价于传统 for 循环里拼 List<Long>
        List<String> nameList = users.stream()
                .map(User::getName)
                .collect(Collectors.toList());
        System.out.println("提取名字列表: " + nameList);
        // 输出：提取名字列表: [Tom, Jack, Bob, Alice]

        // =========================
        // 8. 经典套路：分组转 Map（toMap）
        // =========================
        // name -> User 的 Map
        Map<String, User> nameToUser = users.stream()
                .collect(Collectors.toMap(User::getName, u -> u));
        System.out.println("名字转Map: " + nameToUser.keySet());
        // 输出：名字转Map: [Tom, Jack, Bob, Alice]

        // 分组：按技能归类 User（groupingBy + mapping）
        Map<String, List<String>> usersByTag = users.stream()
                .flatMap(u -> u.getTags().stream()
                        .map(tag -> new AbstractMap.SimpleEntry<>(tag, u.getName())))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue, Collectors.toList())));
        System.out.println("按技能分组: " + usersByTag);
        // 输出：按技能分组: {go=[Bob], java=[Tom, Jack, Alice], ...}

        // =========================
        // 9. 经典套路：统计（sum / average / count）
        // =========================
        double avgAge = users.stream()
                .mapToInt(User::getAge)
                .average()
                .orElse(0);
        System.out.println("平均年龄: " + avgAge);
        // 输出：平均年龄: 23.25

        long countOver20 = users.stream()
                .filter(u -> u.getAge() > 20)
                .count();
        System.out.println("大于20的人数: " + countOver20);
        // 输出：大于20的人数: 2

        // 汇总统计（一次拿到 数量/和/最小值/平均值/最大值）
        IntSummaryStatistics stats = users.stream()
                .mapToInt(User::getAge)
                .summaryStatistics();
        System.out.println("统计: " + stats);
        // 输出：统计: IntSummaryStatistics{count=4, sum=93, min=18, average=23.250000, max=30}

        // =========================
        // 10. 面试坑：Stream 不能重复使用
        // =========================
        Stream<String> stream = Arrays.asList("a", "b").stream();
        // 用一次后 stream 就关闭了
        long c1 = stream.count();
        // stream.count();   // 报错：IllegalStateException: stream has already been operated upon or closed
        System.out.println("第一次count: " + c1);
        // 输出：第一次count: 2
        // 需要复用就重新创建 stream，不要保存 Stream 变量反复使用
        long c2 = Arrays.asList("a", "b").stream().count();

        // =========================
        // 11. 面试坑：无限流 / 并行流
        // =========================
        // 无限流：Stream.iterate / Stream.generate 配合 limit 使用，否则死循环
        // Stream.iterate(0, n -> n + 1).filter(n -> n > 100).findFirst();  // 找不到会永远跑
        // 正确：Stream.iterate(0, n -> n + 1).limit(1000).filter(n -> n > 100).findFirst();

        // 并行流（parallelStream）注意：
        // - 数据量小不要用，线程切换开销更大
        // - 共享可变状态（如往同一个 List 里 add）会出并发问题
        // - 顺序依赖操作（limit/findFirst）并行流不保证结果顺序
        // Spring 场景基本用串行流就够

        // =========================
        // 12. 面试坑：toMap key 重复直接抛异常
        // =========================
        // 当 key 有重复时，第二个 collect 直接抛 IllegalStateException
        List<User> withDupName = Arrays.asList(
                new User("Tom", 20, Collections.emptyList()),
                new User("Tom", 25, Collections.emptyList())
        );
        try {
            // 会抛异常：Duplicate key Tom
            Map<String, User> dupMap = withDupName.stream()
                    .collect(Collectors.toMap(User::getName, u -> u));
        } catch (IllegalStateException e) {
            System.out.println("toMap重复key抛异常: " + e.getMessage());
            // 输出：toMap重复key抛异常: Duplicate key Tom (attempted merging values Tom:20 and Tom:25)
        }
        // 解决：第三个参数 merge 函数（保留新值 or 拼接）
        Map<String, User> safeMap = withDupName.stream()
                .collect(Collectors.toMap(User::getName, u -> u, (oldV, newV) -> newV));
        System.out.println("带merge的toMap: " + safeMap);
        // 输出：带merge的toMap: {Tom=Tom:25}（冲突时保留新值）
    }
}