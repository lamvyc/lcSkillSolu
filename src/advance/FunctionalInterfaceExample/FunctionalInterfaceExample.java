package advance.FunctionalInterfaceExample;

import java.util.*;
import java.util.function.*;

/**
 * 函数式接口速查（lambda 和 Stream 的地基）
 *
 * 索引：
 * 1. 最小知识 —— 函数式接口是什么，为什么存在
 * 2. 高频 API：Predicate<T>（判断）
 * 3. 高频 API：Function<T,R>（转换）
 * 4. 高频 API：Consumer<T>（消费）
 * 5. 高频 API：Supplier<T>（供给）
 * 6. 高频 API：特殊化（IntFunction / BiFunction / BiConsumer）
 * 7. 经典套路：方法引用（:: 写法）
 * 8. 经典套路：Stream 底层看函数式接口
 * 9. 面试坑：lambda 捕获变量必须是 final 或 effectively final
 * 10. 面试坑：函数式接口 vs 匿名内部类
 */
public class FunctionalInterfaceExample {
    public static void main(String[] args) {
        // =========================
        // 1. 最小知识
        // =========================
        // 函数式接口：只有一个抽象方法的接口
        // 验证注解：@FunctionalInterface（有两个抽象方法会编译报错）
        // lambda 是函数式接口的"简洁匿名实现"
        // Stream 的 filter/map/forEach 底层都是函数式接口
        // Java 内置 43 个函数式接口，刷码必会的 4 个：
        //   Predicate<T>   -> boolean test(T)        判断
        //   Function<T,R>  -> R apply(T)             转换
        //   Consumer<T>    -> void accept(T)         消费
        //   Supplier<T>    -> T get()                供给

        // =========================
        // 2. Predicate<T>（判断 -> boolean）
        // Stream.filter 的参数就是 Predicate
        // =========================
        Predicate<String> isLong = s -> s.length() > 4;
        System.out.println("Predicate判断: " + isLong.test("hello"));
        // 输出：Predicate判断: true
        System.out.println("Predicate判断: " + isLong.test("hi"));
        // 输出：Predicate判断: false

        // 组合：and / or / negate
        Predicate<String> startsWithJ = s -> s.startsWith("j");
        Predicate<String> longAndJ = isLong.and(startsWithJ);
        System.out.println("and组合: " + longAndJ.test("java"));
        // 输出：and组合: false（java 长度4不满足 isLong）
        System.out.println("and组合: " + longAndJ.test("javascript"));
        // 输出：and组合: true

        // 应用场景：Stream.filter
        List<String> words = Arrays.asList("java", "spring", "hi", "boot");
        List<String> filtered = words.stream()
                .filter(isLong)   // 直接传 Predicate
                .toList();
        System.out.println("filter用Predicate: " + filtered);
        // 输出：filter用Predicate: [spring]

        // =========================
        // 3. Function<T,R>（转换 T -> R）
        // Stream.map 的参数就是 Function
        // =========================
        Function<String, Integer> lengthFunc = s -> s.length();
        System.out.println("Function转换: " + lengthFunc.apply("hello"));
        // 输出：Function转换: 5

        // 组合：compose（先执行参数） / andThen（后执行参数）
        Function<String, String> toUpper = s -> s.toUpperCase();
        Function<String, Integer> upperLength = toUpper.andThen(lengthFunc);
        System.out.println("andThen组合: " + upperLength.apply("hello"));
        // 输出：andThen组合: 5

        // 应用场景：Stream.map
        List<Integer> lengths = words.stream()
                .map(lengthFunc)   // 直接传 Function
                .toList();
        System.out.println("map用Function: " + lengths);
        // 输出：map用Function: [4, 6, 2, 4]

        // 特殊化：IntFunction / LongFunction / DoubleFunction 避免装箱
        IntFunction<String> intToString = i -> "数字:" + i;
        System.out.println("IntFunction: " + intToString.apply(42));
        // 输出：IntFunction: 数字:42

        // =========================
        // 4. Consumer<T>（消费 -> void）
        // Stream.forEach 的参数就是 Consumer
        // =========================
        Consumer<String> print = s -> System.out.print(s + " ");
        // 消费：没有返回值，只能做副作用操作
        words.forEach(print);
        System.out.println();
        // 输出：java spring hi boot

        // andThen：先执行第一个，再执行第二个
        Consumer<String> printLen = s -> System.out.print(s.length() + " ");
        words.forEach(print.andThen(printLen));
        System.out.println();
        // 输出：java 4 spring 6 hi 2 boot 4

        // =========================
        // 5. Supplier<T>（供给 -> T）
        // 延迟加载 / 参数不存在的兜底
        // =========================
        Supplier<Double> random = () -> Math.random();
        System.out.println("Supplier供给: " + random.get());
        // 输出：Supplier供给: 0.xxxx（随机数）

        // 应用场景：Optional.orElseGet 的参数就是 Supplier
        Optional<String> empty = Optional.empty();
        String def = empty.orElseGet(() -> "兜底值");   // lambda 即 Supplier
        System.out.println("orElseGet用Supplier: " + def);
        // 输出：orElseGet用Supplier: 兜底值
        // 关键：Supplier 是惰性的，只有为空时才执行（对比 orElse 无条件执行）

        // =========================
        // 6. 其他常用函数式接口
        // =========================
        // BiFunction<T,U,R>：两个参数 -> 一个结果
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("BiFunction: " + add.apply(3, 5));
        // 输出：BiFunction: 8

        // BiConsumer<T,U>：两个参数消费
        BiConsumer<String, Integer> describe = (name, age) ->
                System.out.println(name + " is " + age + " years old");
        describe.accept("Tom", 25);
        // 输出：Tom is 25 years old

        // UnaryOperator<T>：Function 特殊化，参数和返回同类型
        UnaryOperator<String> addExclaim = s -> s + "!";
        System.out.println("UnaryOperator: " + addExclaim.apply("hello"));
        // 输出：UnaryOperator: hello!

        // BinaryOperator<T>：两个同类型 -> 同类型（reduce 常用）
        BinaryOperator<Integer> max = (a, b) -> a > b ? a : b;
        System.out.println("BinaryOperator: " + max.apply(10, 20));
        // 输出：BinaryOperator: 20

        // =========================
        // 7. 经典套路：方法引用（:: 写法）
        // lambda 的简洁写法，等价于已有方法
        // =========================
        // 静态方法引用：类名::静态方法
        Function<String, Integer> parse = Integer::parseInt;   // 等价 s -> Integer.parseInt(s)
        System.out.println("静态方法引用: " + parse.apply("123"));
        // 输出：静态方法引用: 123

        // 实例方法引用（特定对象）：对象::方法
        String prefix = "Hello, ";
        Function<String, String> concat = prefix::concat;   // 等价 s -> prefix.concat(s)
        System.out.println("实例方法引用: " + concat.apply("World"));
        // 输出：实例方法引用: Hello, World

        // 实例方法引用（类）：类::方法（第一个参数作为调用者）
        Function<String, String> lower = String::toLowerCase;  // 等价 s -> s.toLowerCase()
        System.out.println("类方法引用: " + lower.apply("ABC"));
        // 输出：类方法引用: abc

        // 构造器引用：类::new
        Supplier<List<String>> listFactory = ArrayList::new;    // 等价 () -> new ArrayList<>()
        List<String> newList = listFactory.get();
        System.out.println("构造器引用: " + newList.getClass().getSimpleName());
        // 输出：构造器引用: ArrayList

        // =========================
        // 8. 经典套路：Stream 底层视角
        // =========================
        // list.stream().filter(x -> ...)     底层 filter 接收 Predicate
        // list.stream().map(x -> ...)        底层 map 接收 Function
        // list.stream().forEach(x -> ...)    底层 forEach 接收 Consumer
        // list.stream().reduce(0, (a,b) ->...) 底层接收 BinaryOperator
        // Optional.orElseGet(...)            接收 Supplier
        // 所以会了这四个函数式接口 = 看懂了 Stream 的所有 lambda 参数

        // =========================
        // 9. 面试坑：lambda 捕获变量必须是 final 或 effectively final
        // =========================
        String outside = "outside";
        // outside = "changed";
        // Runnable r = () -> System.out.println(outside);   // 若上面修改了 outside 就编译不过
        // 规则：lambda 内部使用外部局部变量，该变量不能被重新赋值（effectively final）
        // 原因：lambda 捕获的是变量副本，若允许修改会造成数据不一致
        // 解决：用数组/包装类/新变量绕过，但最好是直接不修改

        // =========================
        // 10. 面试坑：lambda vs 匿名内部类
        // =========================
        // 相同点：都能实现函数式接口
        // 不同点：
        // - lambda 不生成额外的 .class 文件（用 invokedynamic），更轻量
        // - lambda 不能访问"非 effectively final"的局部变量（匿名内部类也不行，其实）
        // - lambda 不能有自己的 this（this 指向外部类）；匿名内部类的 this 指向自己
        // - 匿名内部类可以有多个方法；lambda 只能有一个（函数式接口）
        // 实际：能用 lambda 就优先用 lambda
    }
}