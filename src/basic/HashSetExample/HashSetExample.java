package basic.HashSetExample;

import java.util.*;

/**
 * HashSet 刷题速查
 *
 * 刷题最小必要知识：
 * - 存储不重复元素，无序
 * - 平均 O(1) 添加 / 查找 / 删除（最坏 O(n)，极端哈希冲突）
 * - add 返回 boolean：添加成功 true（原本不存在），重复 false
 * - 不允许重复元素，只允许一个 null
 * - 场景：去重、判断存在、记录访问过
 * - 需要保序 / 有序：LinkedHashSet（插入序）、TreeSet（排序序）
 *
 * 索引：
 * 1. 高频 API：创建与增删查（add 返回值 / contains / remove）
 * 2. 高频 API：集合运算（交集 / 并集 / 差集）
 * 3. 高频 API：遍历
 * 4. 经典套路：去重
 * 5. 经典套路：判断存在（两数之和只判存在）
 * 6. 经典套路：记录已访问（环检测 / 重复检测）
 * 7. 经典套路：找第一个重复元素（add 返回值判断）
 * 8. 经典套路：Set 与 List 转换（保序去重用 LinkedHashSet）
 * 9. 面试坑：无序 / 无下标访问
 * 10. 面试坑：自定义对象重写 equals + hashCode
 * 11. 面试坑：集合运算修改原集合 / 可变对象修改后 contains 失效
 */
public class HashSetExample {
    public static void main(String[] args) {
        // =========================
        // 高频 API 1. 创建与增删查
        // =========================
        Set<String> set = new HashSet<>();
        // 添加：返回 true 表示添加成功，false 表示已存在（重复）
        boolean added1 = set.add("apple");
        boolean added2 = set.add("apple");
        System.out.println("第一次添加: " + added1 + ", 重复添加: " + added2);
        // 输出：第一次添加: true, 重复添加: false

        // 判断存在
        System.out.println("含 apple: " + set.contains("apple"));
        // 输出：含 apple: true

        // 删除
        set.add("banana");
        boolean removed = set.remove("banana");
        System.out.println("删除 banana: " + removed + ", 当前: " + set);
        // 输出：删除 banana: true, 当前: [apple]

        // 大小与清空
        set.add("orange");
        System.out.println("大小: " + set.size() + ", 空: " + set.isEmpty());
        // 输出：大小: 2, 空: false

        // =========================
        // 高频 API 2. 集合运算
        // =========================
        Set<Integer> s1 = new HashSet<>(Arrays.asList(1, 2, 3));
        Set<Integer> s2 = new HashSet<>(Arrays.asList(2, 3, 4));

        // 交集：保留 s1 中也在 s2 的元素
        Set<Integer> intersection = new HashSet<>(s1);
        intersection.retainAll(s2);
        System.out.println("交集: " + intersection);
        // 输出：交集: [2, 3]

        // 并集
        Set<Integer> union = new HashSet<>(s1);
        union.addAll(s2);
        System.out.println("并集: " + union);
        // 输出：并集: [1, 2, 3, 4]

        // 差集：s1 有但 s2 没有
        Set<Integer> diff = new HashSet<>(s1);
        diff.removeAll(s2);
        System.out.println("差集: " + diff);
        // 输出：差集: [1]

        // =========================
        // 高频 API 3. 遍历
        // =========================
        Set<String> names = new HashSet<>(Arrays.asList("Tom", "Jack", "Bob"));
        for (String name : names) {
            System.out.println("遍历: " + name);
        }
        // 输出：遍历: Tom / Jack / Bob（无序，顺序不固定）

        // =========================
        // 经典套路 1. 去重
        // =========================
        String[] words = {"apple", "banana", "apple", "orange", "banana", "apple"};
        Set<String> unique = new HashSet<>();
        for (String word : words) {
            unique.add(word);
        }
        System.out.println("去重结果: " + unique);
        // 输出：去重结果: [orange, banana, apple]（顺序不保证）

        // =========================
        // 经典套路 2. 判断存在：两数之和先存 Set（只判存在不取下标）
        // =========================
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (seen.contains(target - num)) {
                System.out.println("找到两数: " + (target - num) + " + " + num);
            }
            seen.add(num);
        }
        // 输出：找到两数: 2 + 7

        // =========================
        // 经典套路 3. 记录已访问：环检测 / 重复检测
        // =========================
        // 例：判断链表是否有环的思路（此处用数组模拟跳转）
        int[] nextIndex = {1, 2, 0, 4, 1};  // next[i] 表示从 i 跳到哪
        Set<Integer> visited = new HashSet<>();
        int cur = 0;
        boolean hasCycle = false;
        while (!visited.contains(cur)) {
            visited.add(cur);
            cur = nextIndex[cur];
            if (cur >= nextIndex.length) {   // 越界说明走完，无环
                break;
            }
            if (visited.contains(cur)) {     // 再次遇到已访问节点
                hasCycle = true;
                break;
            }
        }
        System.out.println("是否存在环: " + hasCycle);
        // 输出：是否存在环: true

        // =========================
        // 经典套路 4. 找第一个重复元素（add 返回值判断）
        // =========================
        for (String word : words) {
            if (!unique.add(word)) {   // 返回 false 说明之前已存在
                System.out.println("第一个重复: " + word);
                break;
            }
        }
        // 输出：第一个重复: banana
        // 注意：unique 之前已装满所有词，所以第一次判断就命中

        // =========================
        // 经典套路 5. Set 与 List 转换
        // =========================
        List<String> list = new ArrayList<>(new HashSet<>(Arrays.asList("a", "b", "a")));
        System.out.println("Set去重后转List: " + list);
        // 输出：Set去重后转List: [a, b]（顺序不保证）
        // 需要保序去重用 LinkedHashSet：
        List<String> ordered = new ArrayList<>(new LinkedHashSet<>(Arrays.asList("b", "a", "b", "c")));
        System.out.println("保序去重: " + ordered);
        // 输出：保序去重: [b, a, c]

        // =========================
        // 面试坑 1. 无序：输出顺序与添加顺序无关
        // =========================
        // Set<String> s = new HashSet<>();
        // s.add("A"); s.add("B"); s.add("C");
        // 遍历结果可能是任意顺序，不能依赖顺序
        // 需要顺序：LinkedHashSet（插入序） / TreeSet（升序）

        // =========================
        // 面试坑 2. HashSet 不是下标访问
        // get(index) 不存在，判断存在用 contains
        // =========================

        // =========================
        // 面试坑 3. 自定义对象要重写 equals + hashCode
        // 否则内容相同的对象会被当作不同元素
        // =========================
        class Point {
            int x, y;

            Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Point)) return false;
                Point p = (Point) o;
                return x == p.x && y == p.y;
            }

            @Override
            public int hashCode() {
                return Objects.hash(x, y);
            }
        }
        Set<Point> points = new HashSet<>();
        points.add(new Point(1, 2));
        System.out.println("重写后相同点判定: " + points.contains(new Point(1, 2)));
        // 输出：重写后相同点判定: true
        // 若不重写 hashCode/equals，这里会是 false

        // =========================
        // 面试坑 4. 集合运算会修改原集合
        // retainAll / addAll / removeAll 都会改变调用方
        // 需要保留原集合时务必先 new 一份拷贝
        // =========================
        // Set<Integer> original = new HashSet<>(s1);
        // Set<Integer> result = new HashSet<>(original);  // 先拷贝再运算

        // =========================
        // 面试坑 5. 可变对象存入后修改，contains 失效
        // 与 HashMap 用可变 key 同理，存进去后别修改内容
        // =========================
    }
}