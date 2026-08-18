package advance.TimeExample;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * 时间处理 java.time 速查（后端第一缺口）
 *
 * 索引：
 * 1. 最小知识 —— 为什么用 java.time 不用 SimpleDateFormat / Date
 * 2. 高频 API：LocalDate / LocalDateTime 创建
 * 3. 高频 API：日期加减（plus / minus）
 * 4. 高频 API：间隔计算（Period / Duration / ChronoUnit.between）
 * 5. 高频 API：格式化与解析（DateTimeFormatter）
 * 6. 高频 API：Instant 与时间戳互转
 * 7. 经典套路：日期比较（isBefore / isAfter / isEqual）
 * 8. 经典套路：取字段（getYear / getMonthValue / getDayOfMonth）
 * 9. 面试坑：SimpleDateFormat 线程不安全 vs DateTimeFormatter 线程安全
 * 10. 面试坑：LocalDateTime 无时区 vs ZonedDateTime / Instant
 * 11. 面试坑：LocalDate 和 LocalDateTime 不能直接互相转换
 */
public class TimeExample {
    public static void main(String[] args) {
        // =========================
        // 1. 最小知识
        // =========================
        // java.time（Java8+）替代 Date / Calendar / SimpleDateFormat
        // - LocalDate：只有年月日（2024-01-15）
        // - LocalDateTime：年月日时分秒
        // - Instant：时间戳（UTC 时刻，可用于存储）
        // - DateTimeFormatter：格式化，线程安全
        // 刷题不用，后端必用：缓存失效时间、过期时间、日志时间、订单时间

        // =========================
        // 2. 创建 LocalDate / LocalDateTime
        // =========================
        LocalDate today = LocalDate.now();
        LocalDate date = LocalDate.of(2024, 3, 15);
        System.out.println("今天: " + today);
        // 输出：今天: 2026-08-11（运行当天）
        System.out.println("指定日期: " + date);
        // 输出：指定日期: 2024-03-15

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime dateTime = LocalDateTime.of(2024, 3, 15, 10, 30, 0);
        System.out.println("指定时间: " + dateTime);
        // 输出：指定时间: 2024-03-15T10:30

        // =========================
        // 3. 日期加减（plus / minus）
        // 返回新对象，原对象不可变
        // =========================
        LocalDate base = LocalDate.of(2024, 1, 31);
        System.out.println("加7天: " + base.plusDays(7));
        // 输出：加7天: 2024-02-07
        System.out.println("加1月: " + base.plusMonths(1));
        // 输出：加1月: 2024-02-29（自动处理 2 月天数）
        System.out.println("减5天: " + base.minusDays(5));
        // 输出：减5天: 2024-01-26
        System.out.println("加2年: " + base.plusYears(2));
        // 输出：加2年: 2026-01-31
        // 注意：月份天数自动处理（1月31日加1月 -> 2月29/28日）

        // LocalDateTime 同样支持 plusMinutes / plusHours / plusSeconds
        LocalDateTime dt = LocalDateTime.of(2024, 3, 15, 23, 50);
        System.out.println("加10分钟: " + dt.plusMinutes(10));
        // 输出：加10分钟: 2024-03-16T00:00（跨天自动进位）

        // =========================
        // 4. 间隔计算（Period / Duration / ChronoUnit）
        // =========================
        LocalDate start = LocalDate.of(2024, 1, 1);
        LocalDate end = LocalDate.of(2024, 3, 15);

        // 年月日间隔：Period
        Period period = Period.between(start, end);
        System.out.println("间隔: " + period.getYears() + "年 " + period.getMonths() + "月 " + period.getDays() + "天");
        // 输出：间隔: 0年 2月 14天

        // 精确天数：ChronoUnit（最常用）
        long days = ChronoUnit.DAYS.between(start, end);
        System.out.println("间隔天数: " + days);
        // 输出：间隔天数: 74

        // 时间间隔：Duration（秒/纳秒）
        LocalDateTime t1 = LocalDateTime.of(2024, 3, 15, 10, 0);
        LocalDateTime t2 = LocalDateTime.of(2024, 3, 15, 12, 30);
        Duration duration = Duration.between(t1, t2);
        System.out.println("间隔分钟: " + duration.toMinutes());
        // 输出：间隔分钟: 150
        System.out.println("间隔小时: " + duration.toHours());
        // 输出：间隔小时: 2

        // =========================
        // 5. 格式化与解析（DateTimeFormatter）
        // =========================
        LocalDateTime formatted = LocalDateTime.of(2024, 3, 15, 10, 30, 45);
        // 自定义格式（线程安全，可定义为 static final）
        DateTimeFormatter pattern = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("格式化: " + formatted.format(pattern));
        // 输出：格式化: 2024-03-15 10:30:45

        // 解析字符串 -> LocalDateTime
        String timeStr = "2024-03-15 10:30:45";
        LocalDateTime parsed = LocalDateTime.parse(timeStr, pattern);
        System.out.println("解析: " + parsed);
        // 输出：解析: 2024-03-15T10:30:45

        // 解析纯日期
        LocalDate parsedDate = LocalDate.parse("2024-03-15");
        System.out.println("解析日期: " + parsedDate);
        // 输出：解析日期: 2024-03-15

        // =========================
        // 6. Instant 与时间戳互转
        // 存储用时间戳（long），展示用 LocalDateTime
        // =========================
        Instant instant = Instant.now();
        System.out.println("当前时间戳(秒): " + instant.getEpochSecond());
        // 输出：当前时间戳(秒): 17xxxxxxxx
        System.out.println("当前时间戳(毫秒): " + instant.toEpochMilli());
        // 输出：当前时间戳(毫秒): 17xxxxxxxxxxx

        // 时间戳 -> LocalDateTime（指定时区，常见 Asia/Shanghai）
        long epochMillis = System.currentTimeMillis();
        LocalDateTime fromEpoch = LocalDateTime.ofInstant(
                Instant.ofEpochMilli(epochMillis), ZoneId.of("Asia/Shanghai"));
        System.out.println("毫秒时间戳转时间: " + fromEpoch);
        // 输出：毫秒时间戳转时间: 2026-08-11T23:xx:xx（上海时区）

        // =========================
        // 7. 经典套路：日期比较
        // =========================
        LocalDate d1 = LocalDate.of(2024, 3, 15);
        LocalDate d2 = LocalDate.of(2024, 5, 1);
        System.out.println("d1在d2之前: " + d1.isBefore(d2));
        // 输出：d1在d2之前: true
        System.out.println("d2在d1之后: " + d2.isAfter(d1));
        // 输出：d2在d1之后: true
        System.out.println("相等: " + d1.isEqual(LocalDate.of(2024, 3, 15)));
        // 输出：相等: true

        // =========================
        // 8. 经典套路：取字段
        // =========================
        LocalDate fieldDate = LocalDate.of(2024, 3, 15);
        System.out.println("年: " + fieldDate.getYear());
        // 输出：年: 2024
        System.out.println("月: " + fieldDate.getMonthValue());
        // 输出：月: 3
        System.out.println("日: " + fieldDate.getDayOfMonth());
        // 输出：日: 15
        System.out.println("星期几: " + fieldDate.getDayOfWeek());
        // 输出：星期几: FRIDAY

        // =========================
        // 9. 面试坑：SimpleDateFormat 线程不安全
        // =========================
        // SimpleDateFormat 不是线程安全的，多线程共用会出现错乱时间或异常
        // 旧代码常见：
        // SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        // 如果每个方法里都 new 一个，性能差；如果 static 共享，线程不安全
        // 正确姿势：用 DateTimeFormatter（线程安全，可 static final）

        // =========================
        // 10. 面试坑：LocalDateTime 无时区
        // =========================
        // LocalDateTime 不携带时区信息，单纯是"本地墙钟时间"
        // - 存储时间戳用 Instant（UTC），不要存 LocalDateTime（否则跨时区部署会错乱）
        // - 需要时区时间用 ZonedDateTime
        // - 项目里 接口返回/页面展示 用 LocalDateTime 没问题，
        //   但 跨服务/存库 建议用 Instant 或带时区的时间戳

        // =========================
        // 11. 面试坑：LocalDate 和 LocalDateTime 不能直接互转
        // =========================
        LocalDate ld = LocalDate.of(2024, 3, 15);
        // 需要转 LocalDateTime（补上时间，常用于当天开始/结束时间）
        LocalDateTime startOfDay = ld.atStartOfDay();
        System.out.println("当天开始: " + startOfDay);
        // 输出：当天开始: 2024-03-15T00:00
        LocalDateTime atTime = ld.atTime(23, 59, 59);
        System.out.println("当天结束: " + atTime);
        // 输出：当天结束: 2024-03-15T23:59:59

        // 反过来：LocalDateTime -> LocalDate（取日期部分）
        LocalDateTime ldt = LocalDateTime.of(2024, 3, 15, 10, 30);
        LocalDate onlyDate = ldt.toLocalDate();
        System.out.println("时间转日期: " + onlyDate);
        // 输出：时间转日期: 2024-03-15
    }
}