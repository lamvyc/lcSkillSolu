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
 * 5. 遍历（增强for / 下标遍历）
 * 6. 截取（subList 视图坑）
 * 7. ArrayList 与数组互转（toArray 强转坑）
 * 8. 清空（clear / isEmpty）
 * 9. 删除遍历陷阱（removeIf）
 */
public class ArrayListExample {
    public static void main(String[] args) {
        // =========================
        // 1. 创建与添加
        // =========================
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        // 指定索引插入
        list.add(1, 15);
        System.out.println("添加后: " + list);
        // 输出：添加后: [10, 15, 20, 30]

        // =========================
        // 2. 获取与修改
        // =========================
        int val = list.get(2);
        list.set(2, 25);
        System.out.println("索引2原值=" + val + ", 修改后=" + list);
        // 输出：索引2原值=20, 修改后=[10, 15, 25, 30]

        // =========================
        // 3. 删除
        // =========================
        // 按索引删除
        list.remove(0);
        // Integer集合注意：
        // remove(25) 删除索引25
        // remove(Integer.valueOf(25)) 删除元素25
        list.remove(Integer.valueOf(25));
        System.out.println("删除后: " + list);
        // 输出：删除后: [15, 30]

        // =========================
        // 4. 查询
        // =========================
        list.add(40);
        System.out.println("长度: " + list.size());
        // 输出：长度: 3
        System.out.println("是否存在30: " + list.contains(30));
        // 输出：是否存在30: true
        System.out.println("30的位置: " + list.indexOf(30));
        // 输出：30的位置: 1

        // =========================
        // 5. 遍历
        // =========================
        System.out.print("增强for: ");
        for (int num : list) {
            System.out.print(num + " ");
        }
        // 输出：增强for: 15 30 40
        System.out.println();

        System.out.print("下标遍历: ");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        // 输出：下标遍历: 15 30 40

        // =========================
        // 6. 截取
        // =========================
        List<Integer> sub = list.subList(0, 2);
        System.out.println("\n截取: " + sub);
        // 输出：截取: [15, 30]

        // =========================
        // 7. ArrayList 与数组转换
        // =========================
        // List -> Array（必须传 new Integer[0]，否则强转失败）
        // list.toArray(new T[0])，T 就是你的元素类型。
        /*
        * new T[0] 不是用来装数据的，它是用来告诉 toArray 方法“请创建一个 T[] 类型的数组返回给我”，
        * 因为泛型在运行时丢失了类型信息，必须靠这个参数补回来。
        * */
        Integer[] array = list.toArray(new Integer[0]);
        System.out.println("List转数组: " + Arrays.toString(array));
        // 输出：List转数组: [15, 30, 40]

        // Array -> List
        Integer[] nums = {1, 2, 3};
        List<Integer> newList = new ArrayList<>(Arrays.asList(nums));
        System.out.println("数组转List: " + newList);
        // 输出：数组转List: [1, 2, 3]

        // =========================
        // 8. 清空
        // =========================
        newList.clear();
        System.out.println("清空后是否为空: " + newList.isEmpty());
        // 输出：清空后是否为空: true

        // =========================
        // 9. 删除遍历陷阱
        // =========================
        List<Integer> removeList = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        // 错误：
        // for(Integer n : removeList){
        //     removeList.remove(n);
        // }
        System.out.println(removeList);
        // 推荐：
        removeList.removeIf(n -> n % 2 == 0);
        System.out.println("条件删除: " + removeList);
        // 输出：条件删除: [1, 3]

        // =========================
        // 10. 面试坑 1：subList 是视图不是副本
        // 修改 subList 会反映到原 list
        // 原 list 结构变动后 subList 操作抛 ConcurrentModificationException
        // =========================
        List<Integer> base = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer> view = base.subList(1, 3);
        view.set(0, 99);                      // 修改视图，原 list 也变
        System.out.println("subList修改影响原list: " + base);
        // 输出：subList修改影响原list: [1, 99, 3, 4, 5]
        // base.add(6);                        // 原 list 结构变动后
        // view.get(0);                        // 报错：ConcurrentModificationException
        // 需要独立副本：new ArrayList<>(base.subList(1, 3))

        // =========================
        // 11. 面试坑 2：toArray() 无参版返回 Object[]
        // 直接强转 String[] 会 ClassCastException
        // =========================
        List<String> strList = new ArrayList<>(Arrays.asList("A", "B"));
        // String[] bad = (String[]) strList.toArray();   // 报错：ClassCastException
        String[] good = strList.toArray(new String[0]); // 正确姿势
        System.out.println("toArray正确写法: " + Arrays.toString(good));
        // 输出：toArray正确写法: [A, B]
    }
}