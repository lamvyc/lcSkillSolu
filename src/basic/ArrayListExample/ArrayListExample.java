package basic.ArrayListExample;

import java.util.*;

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
        // List -> Array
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
        // 推荐：
        removeList.removeIf(n -> n % 2 == 0);
        System.out.println("条件删除: " + removeList);
        // 输出：条件删除: [1, 3]
    }
}