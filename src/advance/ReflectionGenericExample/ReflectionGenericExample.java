package advance.ReflectionGenericExample;

import java.lang.annotation.*;
import java.lang.reflect.*;
import java.util.*;

/**
 * 反射与泛型速查（Spring 源码基础设施）
 *
 * 索引：
 * 1. 最小知识 —— 反射能做什么，代价是什么
 * 2. 高频 API：Class 获取（.class / forName / getClass）
 * 3. 高频 API：方法调用（getMethod / invoke）
 * 4. 高频 API：字段操作（getDeclaredField / setAccessible / get/set）
 * 5. 高频 API：注解读取（getAnnotation）
 * 6. 高频 API：构造器（getConstructor / newInstance）
 * 7. 经典套路：Spring 风格的工具方法（读取字段值）
 * 8. 泛型基础：类型擦除
 * 9. 经典套路：getGenericSuperclass 读取泛型参数
 * 10. 面试坑：setAccessible 的条件与安全
 * 11. 面试坑：反射性能慢 / 绕过编译期检查
 */
public class ReflectionGenericExample {

    // 带注解的示例类（注解必须声明在类级别，不能声明在方法内部）
    @Retention(RetentionPolicy.RUNTIME)
    @interface MyAnnotation {
        String value() default "";
    }

    @MyAnnotation("重要类")
    static class Person {
        private String name;
        private int age;

        public Person() {}

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @MyAnnotation("重要方法")
        public String greet(String prefix) {
            return prefix + name + "(" + age + ")";
        }

        public String toString() {
            return name + ":" + age;
        }
    }

    // 泛型解析演示：BaseDao<T>
    abstract static class BaseDao<T> {
        // 运行时尝试拿到 T 的实际类型
        @SuppressWarnings("unchecked")
        Class<T> resolveType() {
            ParameterizedType type = (ParameterizedType) getClass().getGenericSuperclass();
            return (Class<T>) type.getActualTypeArguments()[0];
        }
    }

    static class UserDao extends BaseDao<String> {
    }

    public static void main(String[] args) throws Exception {
        // =========================
        // 1. 最小知识
        // =========================
        // 反射：运行时获取类的结构（方法/字段/构造器/注解）并操作
        // Spring 依赖：@Autowired 注入、@GetMapping 路由、MyBatis 映射都靠反射
        // 代价：
        // - 性能慢（比直接调用慢几个数量级，有缓存优化可缓解）
        // - 绕过编译期检查（字段不存在/类型不匹配运行时才炸）
        // - 可读性差
        // 后端代码里"框架内部"大量反射，"业务代码"尽量少用

        // =========================
        // 2. 获取 Class 对象的三种方式
        // =========================
        // 方式1：类名.class（编译期就确定）
        Class<?> c1 = Person.class;
        // 方式2：对象.getClass()（运行时）
        Person p = new Person("Tom", 25);
        Class<?> c2 = p.getClass();
        // 方式3：Class.forName（字符串，运行时才发现类，驱动加载）
        Class<?> c3 = Class.forName("advance.ReflectionGenericExample.ReflectionGenericExample$Person");
        System.out.println("forName获取类: " + c3.getSimpleName());
        // 输出：forName获取类: Person
        // 注意：内部类的全限定名用 $ 分隔（外层$内部类）

        // =========================
        // 3. 反射调用方法
        // 注意：getMethod 只能拿 public 方法（含继承的）
        // =========================
        Method greetMethod = Person.class.getMethod("greet", String.class);
        // 第一个参数是目标对象，后面是方法参数
        Object result = greetMethod.invoke(new Person("Alice", 30), "你好，");
        System.out.println("反射调用方法: " + result);
        // 输出：反射调用方法: 你好，Alice(30)

        // getMethod 找不到 private 方法（需要用 getDeclaredMethod）
        // getDeclaredMethod：只能拿本类声明的方法（含 private），不含继承

        // =========================
        // 4. 反射操作字段（private 也能访问）
        // Spring 注入依赖的核心操作
        // =========================
        Person tom = new Person("Tom", 25);
        // 读取 private 字段
        Field nameField = Person.class.getDeclaredField("name");
        nameField.setAccessible(true);   // 突破 private 限制（Java9+ 模块系统可能受限，见坑10）
        Object nameValue = nameField.get(tom);
        System.out.println("反射读字段: " + nameValue);
        // 输出：反射读字段: Tom

        // 写入 private 字段
        nameField.set(tom, "Jerry");
        System.out.println("反射写字段后: " + tom);
        // 输出：反射写字段后: Jerry:25

        // 注意：getField vs getDeclaredField
        // getField：public 字段（含继承）
        // getDeclaredField：本类声明的所有字段（含 private），Spring 用它

        // =========================
        // 5. 反射读取注解
        // Spring 解路由/事务的基础
        // =========================
        Method greetWithAnno = Person.class.getMethod("greet", String.class);
        MyAnnotation methodAnno = greetWithAnno.getAnnotation(MyAnnotation.class);
        if (methodAnno != null) {
            System.out.println("方法注解: " + methodAnno.value());
            // 输出：方法注解: 重要方法
        }

        // 类上的注解
        MyAnnotation classAnno = Person.class.getAnnotation(MyAnnotation.class);
        if (classAnno != null) {
            System.out.println("类注解: " + classAnno.value());
            // 输出：类注解: 重要类
        }
        // 注意：注解必须标 @Retention(RetentionPolicy.RUNTIME) 才能被反射读到
        // 否则（CLASS 默认）编译后被丢弃，反射 getAnnotation 返回 null

        // =========================
        // 6. 反射创建对象（构造器 + newInstance）
        // =========================
        // 方式1：无参构造
        Class<?> personClass = Person.class;
        Object noArgInstance = personClass.getConstructor().newInstance();
        System.out.println("无参构造反射创建: " + noArgInstance);
        // 输出：无参构造反射创建: null:0
        // 注意：new Person() 编译期写法 -> getConstructor().newInstance()

        // 方式2：带参构造
        Constructor<?> twoArgCtor = personClass.getConstructor(String.class, int.class);
        Object tomInstance = twoArgCtor.newInstance("Tom", 25);
        System.out.println("带参构造反射创建: " + tomInstance);
        // 输出：带参构造反射创建: Tom:25

        // =========================
        // 7. 经典套路：Spring 风格的工具方法
        // =========================
        // 场景：把任意对象的指定字段值读出来（序列化/日志脱敏/动态表头）
        Object target = new Person("Bob", 40);
        String fieldName = "name";
        try {
            Field f = target.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            System.out.println("通用读取字段: " + f.get(target));
            // 输出：通用读取字段: Bob
        } catch (NoSuchFieldException e) {
            System.out.println("字段不存在: " + fieldName);
        }

        // =========================
        // 8. 泛型基础：类型擦除
        // =========================
        // 泛型只在编译期有效，运行时全部擦除为 Object（或边界类型）
        List<String> strList = new ArrayList<>();
        List<Integer> intList = new ArrayList<>();
        System.out.println("运行时类型相同: " + (strList.getClass() == intList.getClass()));
        // 输出：运行时类型相同: true（都是 ArrayList，泛型信息被擦除）
        // 所以：
        // - 运行时无法判断 List<String> 还是 List<Integer>
        // - 反射拿到的方法参数类型是 List（不是 List<String>）
        // - 泛型不能用于基本类型：List<int> 编译不过
        // - 泛型不能 new T()：类型擦除后不知道 T 是什么

        // =========================
        // 9. 经典套路：getGenericSuperclass 读取泛型参数
        // 框架里解析"子类继承时指定的泛型"（如 BaseDao<T>）
        // =========================
        UserDao userDao = new UserDao();
        System.out.println("泛型参数解析: " + userDao.resolveType().getSimpleName());
        // 输出：泛型参数解析: String
        // 原理：class UserDao extends BaseDao<String> 的泛型信息写在字节码里，
        //        getGenericSuperclass 能读出来（这就是 Spring 里 BaseDao 能知道实体类的原理）

        // =========================
        // 10. 面试坑：setAccessible 的条件
        // =========================
        // setAccessible(true) 从 Java9 模块系统开始受限：
        // - 同一个模块内：可以访问
        // - 不同模块：如果目标模块 open 了包（如 java.base 大部分包默认不 open），访问受限
        // - Spring/MyBatis 内部同样用 setAccessible，但对 JDK 内部类加了 --add-opens 启动参数
        // 审查点：业务代码大量 setAccessible 往往说明设计有问题（该用 getter/setter 却绕过了）

        // =========================
        // 11. 面试坑：反射的性能与安全
        // =========================
        // 性能：
        // - 反射 invoke 比直接调用慢 10~100 倍
        // - 热路径（高频循环）不要用反射
        // - 缓解：结果缓存（Method/Field 对象复用，不要每次都 getMethod）
        // 安全：
        // - 反射可以调用 private 方法、修改 final 字段，破坏封装
        // - 防御：安全管理器 SecurityManager（Java17 前）逐层放行
        // 实际场景：业务代码避免用反射，框架里用是正常的
        // AI 审查：业务 Service/Controller 里出现反射通常标记为坏味道
    }
}