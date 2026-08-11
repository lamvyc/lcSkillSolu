package basic.StringExample;

import java.util.*;

public class StringExample {
    public static void main(String[] args) {
        // =========================
        // 1. 创建字符串
        // =========================
        String s1 = "Java";
        String s2 = new String("Spring");
        System.out.println("字符串: " + s1 + "," + s2);
        // 输出：字符串: Java,Spring

        // =========================
        // 2. 字符串比较
        // 注意：不要用==
        // =========================
        String a = "Java";
        String b = new String("Java");
        System.out.println("==比较:" + (a == b));
        // 输出：==比较:false
        System.out.println("equals比较:" + a.equals(b));
        // 输出：equals比较:true

        // =========================
        // 3. 常用查询
        // =========================
        String text = "hello java";
        // 长度
        System.out.println("长度:" + text.length());
        // 输出：长度:10
        // 获取字符
        System.out.println("第0个字符:" + text.charAt(0));
        // 输出：第0个字符:h
        // 查找位置
        System.out.println("java位置:" + text.indexOf("java"));
        // 输出：java位置:6
        // 是否包含
        System.out.println("是否包含java:" + text.contains("java"));
        // 输出：是否包含java:true

        // =========================
        // 4. 字符串截取
        // =========================
        String str = "SpringBoot";
        String sub1 = str.substring(6);
        String sub2 = str.substring(0, 6);
        System.out.println("截取后:" + sub1);
        // 输出：截取后:Boot
        System.out.println("截取前:" + sub2);
        // 输出：截取前:Spring

        // =========================
        // 5. 字符串转换
        // =========================
        // String -> char[]
        char[] chars = str.toCharArray();
        System.out.println("转char数组:" + Arrays.toString(chars));
        // 输出：转char数组:[S, p, r, i, n, g, B, o, o, t]

        // char[] -> String
        String newStr = new String(chars);
        System.out.println("char数组转String:" + newStr);

        // =========================
        // 6. 字符串分割与拼接
        // =========================
        String data = "Java,Spring,Redis";
        String[] arr = data.split(",");
        System.out.println("split:" + Arrays.toString(arr));
        // 输出：split:[Java, Spring, Redis]

        String join = String.join("-", arr);
        System.out.println("join:" + join);
        // 输出：join:Java-Spring-Redis

        // =========================
        // 7. String不可变
        // =========================
        String value = "hello";
        value.concat(" world");
        System.out.println("不可变:" + value);
        // 输出：不可变:hello

        value = value.concat(" world");
        System.out.println("重新赋值:" + value);
        // 输出：重新赋值:hello world

        // =========================
        // 8. StringBuilder
        // 高频字符串拼接
        // =========================
        StringBuilder sb = new StringBuilder();
        sb.append("Java");
        sb.append("-");
        sb.append("Spring");
        System.out.println("append:" + sb);
        // 输出：append:Java-Spring

        // 转String
        String result = sb.toString();
        System.out.println("Builder转String:" + result);

        // =========================
        // 9. StringBuilder修改
        // =========================
        StringBuilder builder = new StringBuilder("hello");
        // 插入
        builder.insert(5, " Java");
        System.out.println("insert:" + builder);
        // 输出：insert:hello Java

        // 删除
        builder.delete(5, 10);
        System.out.println("delete:" + builder);
        // 输出：delete:hello

        // 反转
        builder.reverse();
        System.out.println("reverse:" + builder);
        // 输出：reverse:olleh

        // =========================
        // 10. 字符串遍历
        // LeetCode高频
        // =========================
        String word = "abc";
        for (int i = 0; i < word.length(); i++) {
            System.out.print(word.charAt(i) + " ");
        }
        // 输出：a b c

        // =========================
        // 11. 字符统计（HashMap结合）
        // =========================
        String countStr = "aabbc";
        Map<Character, Integer> map = new HashMap<>();
        for (char c : countStr.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        System.out.println("\n字符统计:" + map);
        // 输出：字符统计:{a=2, b=2, c=1}
    }
}
