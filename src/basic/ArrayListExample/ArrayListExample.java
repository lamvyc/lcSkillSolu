package basic.ArrayListExample;

import java.util.*;

/**
 * ArrayList 刷题速查
 *
 * 索引：
 * 1. 创建与添加（add / add(index, e)）
 * 2. 获取与修改（get / set）
 * 3. 删除（remove(index) / remove(Object) 的 int/Integer 坑）
 * 4. 查询（size / contains / indexOf）
 * 5. 遍历（增强for / 下标遍历 / Iterator / forEach / Stream）
 * 6. 截取（subList 视图坑）
 * 7. ArrayList 与数组互转（toArray 强转坑）
 * 8. 清空（clear / isEmpty）
 * 9. 删除遍历陷阱（removeIf）
 * 10. subList 视图坑
 * 11. toArray() 无参版强转坑
 */
public class ArrayListExample {
    public static void main(String[] args) {

        // =========================
        // 1. 创建与添加
        // =========================
        System.out.println("========== 1. 创建与添加 ==========");
        List<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30);
        list1.add(1, 15);  // 指定索引插入
        System.out.println("添加后: " + list1);
        // 输出：添加后: [10, 15, 20, 30]
        System.out.println();

        // =========================
        // 2. 获取与修改
        // =========================
        System.out.println("========== 2. 获取与修改 ==========");
        List<Integer> list2 = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
        int oldVal = list2.get(2);
        list2.set(2, 25);
        System.out.println("索引2原值=" + oldVal + ", 修改后=" + list2);
        // 输出：索引2原值=30, 修改后=[10, 20, 25, 40]
        System.out.println();

        // =========================
        // 3. 删除（int/Integer 坑）
        // =========================
        System.out.println("========== 3. 删除（int/Integer 坑） ==========");
        List<Integer> list3 = new ArrayList<>(Arrays.asList(10, 20, 25, 30));
        list3.remove(0);                    // 按索引删除，删除索引0的元素10
        list3.remove(Integer.valueOf(25));  // 按元素删除，删除元素25
        System.out.println("删除后: " + list3);
        // 输出：删除后: [20, 30]

        // ⚠️ 注意：list3.remove(25) 会被解析为 remove(int index)，而不是删除元素25！
        // 正确：list3.remove(Integer.valueOf(25))
        System.out.println();

        // =========================
        // 4. 查询（size / contains / indexOf）
        // =========================
        System.out.println("========== 4. 查询 ==========");
        List<Integer> list4 = new ArrayList<>(Arrays.asList(15, 30, 40));
        System.out.println("长度: " + list4.size());              // 3
        System.out.println("是否存在30: " + list4.contains(30));  // true
        System.out.println("30的位置: " + list4.indexOf(30));     // 1
        System.out.println();

        // =========================
        // 5. 遍历（5种方式）
        // =========================
        System.out.println("========== 5. 遍历（5种方式） ==========");
        List<String> list5 = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));

        // 方式1：普通for（适合ArrayList随机访问）
        System.out.print("方式1 普通for: ");
        for (int i = 0; i < list5.size(); i++) {
            System.out.print(list5.get(i) + " ");
        }
        System.out.println();

        // 方式2：增强for（最简洁）
        System.out.print("方式2 增强for: ");
        for (String s : list5) {
            System.out.print(s + " ");
        }
        System.out.println();

        // 方式3：Iterator（遍历时删除必须用这个）
        System.out.print("方式3 Iterator: ");
        Iterator<String> it = list5.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (s.equals("B")) {
                it.remove();  // 安全删除！
            } else {
                System.out.print(s + " ");
            }
        }
        System.out.println();

        // 方式4：forEach + Lambda（推荐日常使用）
        System.out.print("方式4 forEach Lambda: ");
        list5.forEach(s -> System.out.print(s + " "));
        System.out.println();

        // 方式5：Stream（支持过滤、映射等函数式操作）
        System.out.print("方式5 Stream过滤: ");
        list5.stream()
                .filter(s -> !s.equals("C"))
                .forEach(s -> System.out.print(s + " "));
        System.out.println("\n");

        // =========================
        // 6. 截取（subList）
        // =========================
        System.out.println("========== 6. 截取（subList） ==========");
        List<Integer> list6 = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
        List<Integer> sub = list6.subList(0, 2);
        System.out.println("原始list: " + list6);
        System.out.println("截取 [0, 2): " + sub);
        System.out.println();

        // =========================
        // 7. ArrayList 与数组互转
        // =========================
        System.out.println("========== 7. ArrayList 与数组互转 ==========");

        // List -> Array
        List<String> list7 = new ArrayList<>(Arrays.asList("A", "B", "C"));
        String[] array = list7.toArray(new String[0]);  // 正确姿势！
        System.out.println("List转数组: " + Arrays.toString(array));

        // Array -> List
        Integer[] nums = {1, 2, 3};
        List<Integer> listFromArray = new ArrayList<>(Arrays.asList(nums));
        System.out.println("数组转List: " + listFromArray);
        System.out.println();

        // =========================
        // 8. 清空（clear / isEmpty）
        // =========================
        System.out.println("========== 8. 清空 ==========");
        List<Integer> list8 = new ArrayList<>(Arrays.asList(1, 2, 3));
        list8.clear();
        System.out.println("清空后是否为空: " + list8.isEmpty());  // true
        System.out.println();

        // =========================
        // 9. 删除遍历陷阱（removeIf）
        // =========================
        System.out.println("========== 9. 删除遍历陷阱（removeIf） ==========");
        List<Integer> list9 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));

        // ❌ 错误：在增强for中删除会抛 ConcurrentModificationException
        // for (Integer n : list9) {
        //     if (n % 2 == 0) list9.remove(n);
        // }

        // ✅ 正确：使用 removeIf
        list9.removeIf(n -> n % 2 == 0);
        System.out.println("删除偶数后: " + list9);
        // 输出：删除偶数后: [1, 3, 5]
        System.out.println();

        // =========================
        // 10. 面试坑：subList 是视图不是副本
        // =========================
        System.out.println("========== 10. 面试坑：subList 视图 ==========");
        List<Integer> list10 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer> view = list10.subList(1, 3);
        view.set(0, 99);  // 修改视图会反映到原list
        System.out.println("修改视图后原list: " + list10);
        // 输出：修改视图后原list: [1, 99, 3, 4, 5]

        // ⚠️ 原list结构变动后，view操作会抛 ConcurrentModificationException
        // list10.add(6);
        // view.get(0);  // 报错！

        // ✅ 如果不需要视图，转成独立副本：
        List<Integer> copy = new ArrayList<>(list10.subList(1, 3));
        System.out.println("独立副本: " + copy);
        System.out.println();

        // =========================
        // 11. 面试坑：toArray() 无参版返回 Object[]
        // =========================
        System.out.println("========== 11. 面试坑：toArray() 强转 ==========");
        List<String> list11 = new ArrayList<>(Arrays.asList("A", "B"));

        // ❌ 错误：toArray() 返回 Object[]，强转会 ClassCastException
        // String[] bad = (String[]) list11.toArray();

        // ✅ 正确：传入 new String[0]
        String[] good = list11.toArray(new String[0]);
        System.out.println("toArray正确写法: " + Arrays.toString(good));
        // 输出：toArray正确写法: [A, B]
    }
}

/**
 * Arrays.asList() 返回的是"数组壳 List"：
 * 只能修改不能新增，而且改它等于改原数组，基本类型会被当整体！
 * 
 * 
*/