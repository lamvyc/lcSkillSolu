package basic.StringExample;

import java.util.*;

/**
 * 字符串 刷题速查
 *
 * 索引：
 * 1. 创建字符串（字面量 vs new）
 * 2. 字符串比较（== 陷阱 / equals）
 * 3. 常用查询（length / charAt / indexOf / contains）
 * 4. 前缀后缀判断（startsWith / endsWith）
 * 5. 字符串截取（substring）
 * 6. String 与 char[] 转换
 * 7. 大小写转换（toLowerCase / toUpperCase）
 * 8. 字符串分割与拼接（split / join）
 * 9. 字符串替换（replace vs replaceAll 正则坑）
 * 10. 字符串比较大小（compareTo）
 * 11. String 不可变
 * 12. StringBuilder（append / insert / delete / reverse）
 * 13. 字符串遍历
 * 14. 字符统计（HashMap 结合）
 */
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
        // 是否包含（indexOf >= 0 等价）
        System.out.println("是否包含java:" + text.contains("java"));
        // 输出：是否包含java:true

        // =========================
        // 4. 前缀后缀判断
        // 前缀匹配 / 字符串类题目高频
        // =========================
        String prefixStr = "prefix_value";
        System.out.println("以prefix开头: " + prefixStr.startsWith("prefix"));
        // 输出：以prefix开头: true
        System.out.println("以value结尾: " + prefixStr.endsWith("value"));
        // 输出：以value结尾: true
        // 带偏移量的前缀判断
        System.out.println("从第7位开始是value: " + prefixStr.startsWith("value", 7));
        // 输出：从第7位开始是value: true

        // =========================
        // 5. 字符串截取
        // =========================
        String str = "SpringBoot";
        String sub1 = str.substring(6);
        String sub2 = str.substring(0, 6);
        System.out.println("截取后:" + sub1);
        // 输出：截取后:Boot
        System.out.println("截取前:" + sub2);
        // 输出：截取前:Spring
        // 注意：substring 是前闭后开 [start, end)

        // =========================
        // 6. 字符串转换
        // =========================
        // String -> char[]
        char[] chars = str.toCharArray();
        System.out.println("转char数组:" + Arrays.toString(chars));
        // 输出：转char数组:[S, p, r, i, n, g, B, o, o, t]

        // char[] -> String
        String newStr = new String(chars);
        System.out.println("char数组转String:" + newStr);

        // =========================
        // 7. 大小写转换
        // 忽略大小写比较 / 统一归约场景
        // =========================
        String mixed = "Hello World";
        System.out.println("小写: " + mixed.toLowerCase());
        // 输出：小写: hello world
        System.out.println("大写: " + mixed.toUpperCase());
        // 输出：大写: HELLO WORLD
        // 忽略大小写比较：equalsIgnoreCase
        System.out.println("忽略大小写相等: " + "abc".equalsIgnoreCase("ABC"));
        // 输出：忽略大小写相等: true

        // =========================
        // 8. 字符串分割与拼接
        // =========================
        String data = "Java,Spring,Redis";
        String[] arr = data.split(",");
        System.out.println("split:" + Arrays.toString(arr));
        // 输出：split:[Java, Spring, Redis]

        String join = String.join("-", arr);
        System.out.println("join:" + join);
        // 输出：join:Java-Spring-Redis

        // =========================
        // 9. 字符串替换
        // replace：字面量替换，推荐刷题用
        // replaceAll：第一个参数是正则，注意转义坑
        // =========================
        String rep = "a-b-c";
        System.out.println("replace: " + rep.replace("-", "_"));
        // 输出：replace: a_b_c
        // replaceAll 第一个参数是正则，想替换字面量 "." 必须转义
        // rep.replaceAll(".", "_") 会把所有字符替换成 "_"（. 匹配任意字符）
        System.out.println("replaceAll转义点号: " + rep.replaceAll("\\.", "_"));
        // 输出：replaceAll转义点号: a-b-c（没有点号，原样输出）
        // 刷题建议：替换普通字符用 replace，需要正则才用 replaceAll

        // =========================
        // 10. 字符串比较大小
        // compareTo 按字典序比较
        // =========================
        System.out.println("abc vs abd: " + "abc".compareTo("abd"));
        // 输出：abc vs abd: -1（负数说明 abc 更小）
        System.out.println("apple vs banana: " + "apple".compareTo("banana"));
        // 输出：apple vs banana: -1
        // 排序时可直接用 String::compareTo

        // =========================
        // 11. String不可变
        // =========================
        String value = "hello";
        value.concat(" world");
        System.out.println("不可变:" + value);
        // 输出：不可变:hello

        value = value.concat(" world");
        System.out.println("重新赋值:" + value);
        // 输出：重新赋值:hello world

        // =========================
        // 12. StringBuilder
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
        // 13. StringBuilder修改
        // =========================
        StringBuilder builder = new StringBuilder("hello");
        // 插入
        builder.insert(5, " Java");
        System.out.println("insert:" + builder);
        // 输出：insert:hello Java

        // 删除（前闭后开）
        builder.delete(5, 10);
        System.out.println("delete:" + builder);
        // 输出：delete:hello

        // 反转
        builder.reverse();
        System.out.println("reverse:" + builder);
        // 输出：reverse:olleh

        // =========================
        // 14. 字符串遍历
        // LeetCode高频
        // =========================
        String word = "abc";
        for (int i = 0; i < word.length(); i++) {
            System.out.print(word.charAt(i) + " ");
        }
        // 输出：a b c

        // =========================
        // 15. 字符统计（HashMap结合）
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