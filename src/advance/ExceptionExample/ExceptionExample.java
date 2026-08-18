package advance.ExceptionExample;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * 异常处理速查（AI 代码审查高频）
 *
 * 索引：
 * 1. 最小知识 —— 检查异常 vs 运行时异常
 * 2. 高频 API：try-catch-finally
 * 3. 高频 API：try-with-resources（自动关闭资源）
 * 4. 高频 API：自定义异常
 * 5. 经典套路：异常链（cause 保留根因）
 * 6. 经典套路：空集合而不是异常
 * 7. 面试坑：catch 了异常却什么都不做（吞异常）
 * 8. 面试坑：catch Exception 太宽泛
 * 9. 面试坑：return 与 finally 的执行顺序
 * 10. 面试坑：@Transactional 默认只回滚 RuntimeException
 */
public class ExceptionExample {
    public static void main(String[] args) {
        // =========================
        // 1. 最小知识
        // =========================
        // 检查异常（Checked）：
        //   - 编译期强制处理，必须 try-catch 或 throws 抛出
        //   - 例子：IOException / SQLException / FileNotFoundException
        // 运行时异常（Unchecked）：
        //   - 编译期不强制，运行时才抛
        //   - 例子：NullPointerException / IllegalArgumentException / ArithmeticException
        // 错误（Error）：
        //   - JVM 级别的严重问题，不捕获
        //   - 例子：OutOfMemoryError / StackOverflowError
        // 规则：业务异常用运行时异常（Spring 里常见），IO/底层资源用检查异常

        // =========================
        // 2. try-catch-finally 基础
        // =========================
        try {
            int result = 10 / 0;
            System.out.println("不会执行: " + result);
        } catch (ArithmeticException e) {
            System.out.println("捕获算术异常: " + e.getMessage());
            // 输出：捕获算术异常: / by zero
        } finally {
            System.out.println("finally 一定会执行");
            // 输出：finally 一定会执行
        }

        // 多 catch：先子类后父类（顺序错误会编译不过）
        try {
            String s = null;
            s.length();
        } catch (NullPointerException e) {
            System.out.println("捕获NPE");
        } catch (RuntimeException e) {
            System.out.println("捕获运行时异常");
        }

        // =========================
        // 3. try-with-resources（自动关闭资源）
        // 推荐写法：资源实现 AutoCloseable 就能自动关闭
        // =========================
        // 传统写法（Java7 之前）：必须手动在 finally 里 close，容易漏
        // BufferedReader reader = null;
        // try {
        //     reader = new BufferedReader(new FileReader("file.txt"));
        // } catch (IOException e) {
        //     e.printStackTrace();
        // } finally {
        //     if (reader != null) {
        //         try { reader.close(); } catch (IOException e) { }
        //     }
        // }

        // try-with-resources（Java7+）：自动关闭，代码简洁且不会漏
        try (BufferedReader br = Files.newBufferedReader(Path.of("nonexistent.txt"))) {
            String line = br.readLine();
        } catch (IOException e) {
            System.out.println("try-with-resources捕获: " + e.getClass().getSimpleName());
            // 输出：try-with-resources捕获: NoSuchFileException
        }
        // 多个资源：try (A a = ...; B b = ...) { }
        // 注意：资源变量是 final 语义，不能重新赋值

        // =========================
        // 4. 自定义异常
        // =========================
        class BusinessException extends RuntimeException {
            private final String errorCode;

            BusinessException(String errorCode, String message) {
                super(message);
                this.errorCode = errorCode;
            }

            public String getErrorCode() {
                return errorCode;
            }
        }

        try {
            throw new BusinessException("ORDER_NOT_FOUND", "订单不存在");
        } catch (BusinessException e) {
            System.out.println("自定义异常: code=" + e.getErrorCode() + ", msg=" + e.getMessage());
            // 输出：自定义异常: code=ORDER_NOT_FOUND, msg=订单不存在
        }
        // 惯例：业务异常继承 RuntimeException，让 Spring 事务回滚并统一处理
        // 命名：XXXException，构造里带 errorCode，方便前端提示

        // =========================
        // 5. 经典套路：异常链（保留根因）
        // =========================
        try {
            try {
                throw new IllegalArgumentException("根因");
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("外层包裹", e);   // 把 cause 传进去
            }
        } catch (RuntimeException e) {
            System.out.println("外层异常: " + e.getMessage());
            System.out.println("根因异常: " + e.getCause().getMessage());
            // 输出：
            // 外层异常: 外层包裹
            // 根因异常: 根因
        }
        // 好处：日志里能 show full stacktrace 到最底层原因
        // 坑：很多人 throw new RuntimeException(e.getMessage()) 丢了 cause，排查困难

        // =========================
        // 6. 经典套路：空集合而不是异常
        // 查询无结果时，返回空集合不是抛异常
        // =========================
        List<String> emptyResult = findByIds();
        // 规范做法：找不到返回 Collections.emptyList()，调用方不用判空
        System.out.println("空集合大小: " + emptyResult.size());
        // 输出：空集合大小: 0
        // 对比坏味道：查到空抛异常 NPE 或让调用方判 null
        // AI 审查点：方法返回 List 却可能返回 null，是高频坏味道

        // =========================
        // 7. 面试坑：catch 了异常却什么都不做（吞异常）
        // =========================
        try {
            // 模拟异常
            throw new IllegalArgumentException("重要错误");
        } catch (IllegalArgumentException e) {
            // 空 catch 块：异常被吞掉，问题无法排查
            // e.printStackTrace();   // 至少有日志
            // throw new RuntimeException(e);  // 或者转成运行时异常抛出去
            // log.warn("操作失败", e);
            System.out.println("【坏味道示范】catch 块为空，异常被吞");
            // 输出：【坏味道示范】catch 块为空，异常被吞
        }
        // AI 审查：空 catch 或 catch 里只有注释，通常标记为 Blocked
        // 至少打日志，或者用 Lombok @SneakyThrows 明确意图

        // =========================
        // 8. 面试坑：catch Exception 太宽泛
        // =========================
        // try {
        //     ...
        // } catch (Exception e) {   // 太宽泛：NPE、IO异常、业务异常全被吞
        //     ...
        // }
        // 建议：
        // - 明确捕获特定异常类型（IOException、BusinessException）
        // - 多异常用多 catch 或 | 合并
        // - 确实需要捕获所有异常时，至少区分业务异常和系统异常
        try {
            parseNumber("abc");
        } catch (NumberFormatException | NullPointerException e) {
            System.out.println("多异常合并捕获: " + e.getClass().getSimpleName());
            // 输出：多异常合并捕获: NumberFormatException
        }

        // =========================
        // 9. 面试坑：return 与 finally 的执行顺序
        // =========================
        System.out.println("finally返回值: " + testFinally());
        // 输出：finally返回值: 123
        // 原因：finally 里的 return 会覆盖 try 里的 return
        // 教训：不要在 finally 里写 return（AI 审查会标记）

        // =========================
        // 10. 面试坑：@Transactional 默认只回滚 RuntimeException
        // =========================
        // Spring 事务默认只对 RuntimeException 和 Error 回滚
        // 如果业务方法里 try-catch 把异常吃掉，事务不会回滚
        // 错误示范：
        // @Transactional
        // public void transfer() {
        //     try {
        //         // 转账逻辑
        //     } catch (Exception e) {
        //         // 吞掉异常 -> 事务不会回滚！钱少了一笔
        //     }
        // }
        // 正确：
        // @Transactional
        // public void transfer() {
        //     // 让 RuntimeException 抛出去 -> 事务自动回滚
        //     // 或显式指定：@Transactional(rollbackFor = Exception.class)
        // }
        // AI 审查高频：方法标了 @Transactional，内部却 catch 住所有异常
    }

    // 模拟查询无结果
    static List<String> findByIds() {
        return Collections.emptyList();
    }

    static void parseNumber(String s) {
        Integer.parseInt(s);
    }

    // finally 与 return 顺序演示
    static int testFinally() {
        try {
            return 100;
        } finally {
            return 123;   // finally 里的 return 覆盖了 try 里的
        }
    }
}