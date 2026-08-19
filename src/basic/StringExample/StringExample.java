package basic.StringExample;

import java.util.*;

/**
 * String / StringBuilder 刷题速查
 *
 * 核心认知：
 * String    → 一个字符串
 * char[]    → 字符串拆成字符后，适合逐字符操作
 * String[]  → 多个字符串
 * StringBuilder → 可变字符串，适合频繁修改/拼接
 *
 * 索引：
 * 1. 创建字符串
 * 2. 字符串比较
 * 3. 长度 / 判空
 * 4. 字符访问 / 遍历
 * 5. 查找
 * 6. 前缀 / 后缀
 * 7. 截取
 * 8. String ↔ char[]
 * 9. 大小写 / 空白处理
 * 10. split / join
 * 11. replace / replaceAll
 * 12. compareTo
 * 13. String 不可变
 * 14. StringBuilder
 * 15. StringBuilder 修改
 * 16. String[] / char[] 区别
 * 17. 字符统计
 */
public class StringExample {

    public static void main(String[] args) {

        // =========================
        // 1. 创建字符串
        // =========================
        String s1 = "Java";
        String s2 = new String("Java");

        // 刷题/日常开发：直接使用字面量即可
        System.out.println(s1);
        System.out.println(s2);


        // =========================
        // 2. 字符串比较
        // =========================
        String a = "Java";
        String b = new String("Java");

        // == 比较的是引用地址，不是字符串内容
        System.out.println(a == b);        // false

        // equals 比较字符串内容
        System.out.println(a.equals(b));   // true

        // 忽略大小写
        System.out.println("java".equalsIgnoreCase("JAVA")); // true


        // =========================
        // 3. 长度 / 判空
        // =========================
        String text = "hello";

        System.out.println(text.length());       // 5
        System.out.println(text.isEmpty());      // false
        System.out.println(text.isBlank());      // false

        // isEmpty：长度是否为 0
        // isBlank：是否为空字符串或只包含空白字符

        // Java 11+
        System.out.println("  hello  ".strip()); // hello
        System.out.println("  hello  ".trim());  // hello


        // =========================
        // 4. 字符访问 / 遍历
        // =========================
        String word = "abc";

        // 获取指定位置字符
        System.out.println(word.charAt(0)); // a

        // String → char[] 后遍历
        for (char c : word.toCharArray()) {
            System.out.print(c + " ");
        }
        // a b c

        System.out.println();

        // 直接通过下标遍历，注意：字符串不能下标，word[i]不行
        for (int i = 0; i < word.length(); i++) {
            System.out.print(word.charAt(i) + " ");
        }
        // a b c

        System.out.println();


        // =========================
        // 5. 查找
        // =========================
        String str = "hello java java";

        // 第一次出现的位置
        System.out.println(str.indexOf("java"));     // 6

        // 最后一次出现的位置
        System.out.println(str.lastIndexOf("java")); // 11

        // 不存在返回 -1
        System.out.println(str.indexOf("python"));   // -1

        // 是否包含
        System.out.println(str.contains("java"));    // true

        // 判断是否存在：
        // indexOf(...) >= 0


        // =========================
        // 6. 前缀 / 后缀
        // =========================
        String path = "/api/user/list";

        System.out.println(path.startsWith("/api")); // true
        System.out.println(path.endsWith("list"));   // true

        // 指定位置开始判断前缀
        String prefixStr = "prefix_value";
        System.out.println(
                prefixStr.startsWith("value", 7)
        ); // true


        // =========================
        // 7. 字符串截取
        // =========================
        String spring = "SpringBoot";

        // 从 start 截取到结尾
        String sub1 = spring.substring(6);
        System.out.println(sub1); // Boot

        // [start, end)
        String sub2 = spring.substring(0, 6);
        System.out.println(sub2); // Spring

        // 记忆：
        // substring(start, end)
        // 前闭后开 [start, end)


        // =========================
        // 8. String ↔ char[]
        // =========================

        // String → char[]
        char[] chars = spring.toCharArray();
        System.out.println(Arrays.toString(chars));
        // [S, p, r, i, n, g, B, o, o, t]

        // char[] → String
        String newStr = new String(chars);
        System.out.println(newStr);
        // SpringBoot

        // 刷题中：
        // 需要修改单个字符 → char[] 更方便
        chars[0] = 's';
        System.out.println(new String(chars));
        // springBoot


        // =========================
        // 9. 大小写 / 空白处理
        // =========================
        String mixed = " Hello World ";

        System.out.println(mixed.toLowerCase());
        //  hello world

        System.out.println(mixed.toUpperCase());
        //  HELLO WORLD

        System.out.println(mixed.trim());
        // Hello World

        System.out.println(mixed.strip());
        // Hello World


        // =========================
        // 10. split / join
        // =========================

        // String → String[]
        String data = "Java,Spring,Redis";
        String[] arr = data.split(",");

        System.out.println(Arrays.toString(arr));
        // [Java, Spring, Redis]

        // String[] → String
        String joined = String.join("-", arr);

        System.out.println(joined);
        // Java-Spring-Redis

        // 核心：
        // split → 拆分
        // join  → 拼接


        // =========================
        // 11. replace / replaceAll
        // =========================
        String rep = "a-b-c";

        // 普通字符串替换
        System.out.println(
                rep.replace("-", "_")
        );
        // a_b_c

        // replaceAll：第一个参数是正则表达式
        System.out.println(
                "a1b2c3".replaceAll("\\d", "_")
        );
        // a_b_c

        // 刷题：
        // 普通替换 → replace
        // 正则替换 → replaceAll

        // 注意：
        // "." 是正则中的特殊字符
        // "." → 任意字符
        // "\\." → 字面量 .


        // =========================
        // 12. compareTo
        // =========================
        System.out.println(
                "abc".compareTo("abd")
        );
        // 负数 → abc < abd

        System.out.println(
                "abc".compareTo("abc")
        );
        // 0 → 相等

        System.out.println(
                "abd".compareTo("abc")
        );
        // 正数 → abd > abc

        // 记忆：
        // < 0 → 小
        // = 0 → 相等
        // > 0 → 大


        // =========================
        // 13. String 不可变
        // =========================
        String value = "hello";

        value.concat(" world");

        // String 不可变
        System.out.println(value);
        // hello

        // 必须重新赋值
        value = value.concat(" world");

        System.out.println(value);
        // hello world


        // =========================
        // 14. StringBuilder
        // =========================

        // String：不可变
        // StringBuilder：可变

        StringBuilder sb = new StringBuilder();

        sb.append("Java");
        sb.append("-");
        sb.append("Spring");

        System.out.println(sb);
        // Java-Spring

        // 转 String
        String result = sb.toString();
        System.out.println(result);


        // =========================
        // 15. StringBuilder 修改
        // =========================
        StringBuilder builder = new StringBuilder("hello");

        // 插入
        builder.insert(5, " Java");
        System.out.println(builder);
        // hello Java

        // 删除 [start, end)
        builder.delete(5, 10);
        System.out.println(builder);
        // hello

        // 反转
        builder.reverse();
        System.out.println(builder);
        // olleh

        // 常见：
        // append  → 追加
        // insert  → 插入
        // delete  → 删除
        // reverse → 反转


        // =========================
        // 16. char[] vs String[]
        // =========================

        // char[]：一组字符
        char[] charArray = {'a', 'b', 'c'};

        // String[]：多个字符串
        String[] stringArray = {"abc", "def", "java"};

        System.out.println(Arrays.toString(charArray));
        // [a, b, c]

        System.out.println(Arrays.toString(stringArray));
        // [abc, def, java]

        // 记忆：
        // char[]   → ['a', 'b', 'c']
        // String[] → ["abc", "def", "java"]


        // =========================
        // 17. 字符统计
        // =========================
        String countStr = "aabbc";

        Map<Character, Integer> map = new HashMap<>();

        for (char c : countStr.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        System.out.println(map);
        // {a=2, b=2, c=1}
    }
}