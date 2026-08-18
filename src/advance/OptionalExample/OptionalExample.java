package advance.OptionalExample;

import java.util.*;

/**
 * Optional 空值处理速查
 *
 * 索引：
 * 1. 最小知识 —— 什么时候用 Optional，什么时候不要用
 * 2. 高频 API：创建（of / ofNullable / empty）
 * 3. 高频 API：取值（orElse / orElseGet / orElseThrow / get）
 * 4. 高频 API：判断（isPresent / isEmpty）
 * 5. 高频 API：转换（map / flatMap / filter）
 * 6. 经典套路：ifPresent 替代 null 判断
 * 7. 经典套路：链式取值（map + orElse）
 * 8. 经典套路：Stream 中结合 Optional
 * 9. 面试坑：orElse vs orElseGet 区别（orElse 无条件求值）
 * 10. 面试坑：不要用 Optional 做字段类型 / 方法参数
 * 11. 面试坑：get() 不判空直接抛 NoSuchElementException
 */
public class OptionalExample {
    public static void main(String[] args) {
        // =========================
        // 1. 最小知识
        // =========================
        // 场景：方法返回值可能为 null 时，用 Optional 显式表达"可能没有"
        // 场景：链式取值，避免层层 if (x != null) 嵌套
        // 不要用：
        // - 类字段类型（会使序列化/equals/hashCode 复杂化）
        // - 方法参数（会增加调用方负担，可选参数用重载/Builder）
        // - 集合本身（空集合用 Collections.emptyList() 而不是 Optional）
        // 参考：Guava 作者建议，Optional 主要用于返回值

        // =========================
        // 2. 创建 Optional
        // =========================
        // of：值一定非 null，传 null 直接抛 NPE
        Optional<String> nonNull = Optional.of("hello");
        System.out.println("of: " + nonNull.get());
        // 输出：of: hello
        // Optional.of(null);   // 报错：NullPointerException

        // ofNullable：可能为 null（最常用）
        Optional<String> maybeNull = Optional.ofNullable(null);
        System.out.println("ofNullable空: " + maybeNull.isEmpty());
        // 输出：ofNullable空: true
        Optional<String> maybeValue = Optional.ofNullable("world");
        System.out.println("ofNullable有值: " + maybeValue.isPresent());
        // 输出：ofNullable有值: true

        // empty：明确的空 Optional
        Optional<String> empty = Optional.empty();
        System.out.println("empty: " + empty.isEmpty());
        // 输出：empty: true

        // =========================
        // 3. 取值
        // =========================
        Optional<String> opt = Optional.ofNullable("hello");
        // orElse：空时给默认值（参数无条件求值，详见面试坑 9）
        String v1 = opt.orElse("default");
        System.out.println("orElse: " + v1);
        // 输出：orElse: hello

        // orElseGet：空时才执行函数（推荐，避免无谓调用）
        String v2 = opt.orElseGet(() -> "default");
        System.out.println("orElseGet: " + v2);
        // 输出：orElseGet: hello

        // orElseThrow：空时抛异常（后端校验常用）
        String v3 = opt.orElseThrow(() -> new IllegalArgumentException("值不能为空"));
        System.out.println("orElseThrow: " + v3);
        // 输出：orElseThrow: hello

        // get：不推荐直接调用，必须配合 isPresent 判断
        // 空 Optional 调 get() 抛 NoSuchElementException（详见面试坑 11）

        // =========================
        // 4. 判断
        // =========================
        Optional<String> empty2 = Optional.empty();
        System.out.println("有值: " + empty2.isPresent());
        // 输出：有值: false
        System.out.println("为空: " + empty2.isEmpty());
        // 输出：为空: true

        // =========================
        // 5. 转换（map / flatMap / filter）
        // =========================
        Optional<String> name = Optional.ofNullable("Alice");

        // map：有值则转换，空则保持空
        Optional<Integer> length = name.map(String::length);
        System.out.println("map后长度: " + length.orElse(0));
        // 输出：map后长度: 5

        // filter：按条件过滤，不满足变空
        Optional<String> filtered = name.filter(s -> s.startsWith("A"));
        System.out.println("filter保留: " + filtered.orElse("被过滤"));
        // 输出：filter保留: Alice
        Optional<String> filtered2 = name.filter(s -> s.length() > 10);
        System.out.println("filter剔除: " + filtered2.orElse("被过滤"));
        // 输出：filter剔除: 被过滤

        // flatMap：map 的函数返回 Optional，避免嵌套 Optional
        Optional<String> outer = Optional.ofNullable("hello");
        Optional<Integer> flatLen = outer.flatMap(s -> Optional.of(s.length()));
        System.out.println("flatMap: " + flatLen.orElse(0));
        // 输出：flatMap: 5
        // 对比：map 如果函数返回 Optional，会得到 Optional<Optional<Integer>>
        Optional<Optional<Integer>> nested = outer.map(s -> Optional.of(s.length()));
        System.out.println("map嵌套: " + nested);
        // 输出：map嵌套: Optional[Optional[5]]

        // =========================
        // 6. 经典套路：ifPresent 替代 null 判断
        // =========================
        // 传统写法：
        // String r = service.find();
        // if (r != null) {
        //     System.out.println(r);
        // }
        Optional<String> result = Optional.ofNullable("data");
        result.ifPresent(System.out::println);
        // 输出：data
        // ifPresentOrElse（有值/无值都处理，Java9+）
        Optional<String> empty3 = Optional.empty();
        empty3.ifPresentOrElse(
                v -> System.out.println("有值: " + v),
                () -> System.out.println("无值，走兜底"));
        // 输出：无值，走兜底

        // =========================
        // 7. 经典套路：链式取值（map + orElse）
        // 避免多层 if null 嵌套
        // =========================
        // 传统写法：
        // String city = "";
        // if (user != null) {
        //     Address addr = user.getAddress();
        //     if (addr != null && addr.getCity() != null) {
        //         city = addr.getCity();
        //     }
        // }
        // Optional 写法：
        class Address {
            String city;
            String getCity() { return city; }
        }
        class User {
            Address address;
            Address getAddress() { return address; }
        }
        User user = new User();
        String city = Optional.ofNullable(user)
                .map(User::getAddress)
                .map(Address::getCity)
                .orElse("北京");
        System.out.println("链式取城市: " + city);
        // 输出：链式取城市: 北京
        // 注意：链式 map 在任意一环为 null 时自动短路，返回 orElse

        // =========================
        // 8. 经典套路：Stream 中结合 Optional
        // =========================
        // 从列表找第一个匹配项，找不到返回默认值
        List<String> list = Arrays.asList("apple", "banana", "cherry");
        String found = list.stream()
                .filter(s -> s.startsWith("b"))
                .findFirst()
                .orElse("没有匹配");
        System.out.println("Stream查找: " + found);
        // 输出：Stream查找: banana

        String notFound = list.stream()
                .filter(s -> s.startsWith("z"))
                .findFirst()
                .orElse("没有匹配");
        System.out.println("Stream查找: " + notFound);
        // 输出：Stream查找: 没有匹配

        // =========================
        // 9. 面试坑：orElse vs orElseGet
        // =========================
        // orElse(参数) 的参数是"无条件求值"的，即使 Optional 有值也会执行
        // orElseGet(函数) 只有空的时候才执行函数
        // 性能坑：默认值构造开销大时，orElse 白白创建对象
        Optional<String> hasValue = Optional.of("hi");
        String r1 = hasValue.orElse(expensiveDefault());   // expensiveDefault() 照样执行！
        String r2 = hasValue.orElseGet(() -> expensiveDefault());  // 有值不执行
        System.out.println("orElse: " + r1 + ", orElseGet: " + r2);
        // 输出：orElse: hi, orElseGet: hi
        // 实际开发：默认值是从数据库/远程拿的就用 orElseGet，纯字面量用 orElse 无所谓

        // =========================
        // 10. 面试坑：不要用 Optional 做字段类型 / 方法参数
        // =========================
        // 错误示范：
        // class BadUser {
        //     private Optional<String> name;   // 不推荐
        // }
        // public void setName(Optional<String> name) {  // 不推荐
        //     this.name = name;
        // }
        // 原因：字段用 Optional 影响序列化（Jackson 需额外配置）、equals/hashCode 复杂化
        //       方法参数用 Optional 强迫调用方包一层，不友好
        // 正确：字段可为 null 就直接用 null + 注释；可选参数用方法重载

        // =========================
        // 11. 面试坑：get() 不判空直接抛异常
        // =========================
        Optional<String> dangerous = Optional.empty();
        // dangerous.get();   // 报错：NoSuchElementException
        // get() 必须配合 isPresent() 判断，或者直接用 orElse/orElseThrow
        // 后端代码里 get() 出现往往是坏味道，AI 审查会标记
    }

    // 模拟开销大的默认值构造
    static String expensiveDefault() {
        System.out.println("    expensiveDefault() 被调用了");
        return "expensive";
    }
}