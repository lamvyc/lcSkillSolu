package advance.BigDecimalExample;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * BigDecimal 金额精度速查
 *
 * 索引：
 * 1. 最小知识 —— 为什么金额必须用 BigDecimal
 * 2. 高频 API：创建（字符串构造 / valueOf）
 * 3. 高频 API：四则运算（add / subtract / multiply / divide）
 * 4. 高频 API：精度控制（setScale）
 * 5. 高频 API：比较（compareTo vs equals）
 * 6. 经典套路：金额运算链（结果保留两位）
 * 7. 经典套路：金额格式化输出
 * 8. 面试坑：new BigDecimal(0.1) 精度陷阱
 * 9. 面试坑：divide 必须指定舍入模式
 * 10. 面试坑：equals 与 scale 有关，比较用 compareTo
 * 11. 面试坑：除法舍入 - RoundingMode 的选择
 */
public class BigDecimalExample {
    public static void main(String[] args) {
        // =========================
        // 1. 最小知识
        // =========================
        // 浮点数（float/double）用二进制近似表示，0.1 无法精确表示
        // 例子：0.1 + 0.2 = 0.30000000000000004
        // 金额、价格、费率等精度敏感场景必须用 BigDecimal
        // 注意：BigDecimal 是不可变对象，运算返回新对象，原对象不变
        double a = 0.1;
        double b = 0.2;
        System.out.println("double 0.1+0.2: " + (a + b));
        // 输出：double 0.1+0.2: 0.30000000000000004

        // =========================
        // 2. 创建 BigDecimal（重点：用字符串构造）
        // =========================
        // 正确：字符串构造
        BigDecimal price = new BigDecimal("19.99");
        System.out.println("字符串构造: " + price);
        // 输出：字符串构造: 19.99

        // 正确：valueOf（推荐，底层用 toString 处理）
        BigDecimal ratio = BigDecimal.valueOf(0.1);
        System.out.println("valueOf: " + ratio);
        // 输出：valueOf: 0.1

        // 错误：直接传 double（详见面试坑 8）
        // BigDecimal bad = new BigDecimal(0.1);   // 得到 0.1000000000000000055511151231257827...

        // =========================
        // 3. 四则运算
        // =========================
        BigDecimal x = new BigDecimal("10.50");
        BigDecimal y = new BigDecimal("3.20");

        BigDecimal sum = x.add(y);
        System.out.println("加: " + sum);
        // 输出：加: 13.70

        BigDecimal diff = x.subtract(y);
        System.out.println("减: " + diff);
        // 输出：减: 7.30

        BigDecimal product = x.multiply(new BigDecimal("2"));
        System.out.println("乘: " + product);
        // 输出：乘: 21.00

        // 除法必须指定舍入模式和小数位数（详见面试坑 9）
        BigDecimal quotient = x.divide(new BigDecimal("2"), 2, RoundingMode.HALF_UP);
        System.out.println("除: " + quotient);
        // 输出：除: 5.25

        // =========================
        // 4. 精度控制（setScale）
        // 保留小数位，配合舍入模式
        // =========================
        BigDecimal raw = new BigDecimal("3.14159");
        // 保留 2 位，四舍五入
        BigDecimal rounded = raw.setScale(2, RoundingMode.HALF_UP);
        System.out.println("保留2位: " + rounded);
        // 输出：保留2位: 3.14

        // 保留 2 位，直接截断
        BigDecimal truncated = raw.setScale(2, RoundingMode.DOWN);
        System.out.println("直接截断: " + truncated);
        // 输出：直接截断: 3.14

        // 保留 4 位，四舍五入
        BigDecimal rounded4 = raw.setScale(4, RoundingMode.HALF_UP);
        System.out.println("保留4位: " + rounded4);
        // 输出：保留4位: 3.1416

        // =========================
        // 5. 比较（compareTo vs equals）
        // =========================
        BigDecimal v1 = new BigDecimal("1.0");
        BigDecimal v2 = new BigDecimal("1.00");
        System.out.println("compareTo: " + v1.compareTo(v2));
        // 输出：compareTo: 0（数值相等）
        System.out.println("equals: " + v1.equals(v2));
        // 输出：equals: false（scale 不同，1.0 vs 1.00）
        // 金额比较一律用 compareTo（详见面试坑 10）

        // =========================
        // 6. 经典套路：金额运算链（结果保留两位）
        // 后端价格计算统一模式
        // =========================
        BigDecimal unitPrice = new BigDecimal("9.90");
        BigDecimal quantity = new BigDecimal("3");
        // 总价 = 单价 * 数量，保留 2 位四舍五入
        BigDecimal total = unitPrice.multiply(quantity)
                .setScale(2, RoundingMode.HALF_UP);
        System.out.println("总价: " + total);
        // 输出：总价: 29.70

        // 折后价 = 总价 * 0.85，保留 2 位
        BigDecimal discount = new BigDecimal("0.85");
        BigDecimal finalPrice = total.multiply(discount)
                .setScale(2, RoundingMode.HALF_UP);
        System.out.println("折后价: " + finalPrice);
        // 输出：折后价: 25.25

        // =========================
        // 7. 经典套路：金额格式化输出
        // =========================
        // 保持两位小数输出（数据库 Decimal(10,2) 风格）
        BigDecimal amount = new BigDecimal("100");
        BigDecimal formatAmount = amount.setScale(2, RoundingMode.UNNECESSARY);
        // 注意：100 -> 100.00 用 UNNECESSARY 会报错吗？不会，setScale 允许改变 scale
        System.out.println("格式化金额: " + formatAmount);
        // 输出：格式化金额: 100.00

        // 转字符串 / 转 long（避免用 toString 的科学计数法）
        BigDecimal big = new BigDecimal("1234567.89");
        System.out.println("toPlainString: " + big.toPlainString());
        // 输出：toPlainString: 1234567.89
        System.out.println("toString: " + big.toString());
        // 输出：toString: 1234567.89
        // 非常大的数 toString 会变成科学计数法，toPlainString 永远是普通写法

        // =========================
        // 8. 面试坑：new BigDecimal(0.1) 精度陷阱
        // =========================
        // new BigDecimal(0.1) 把 double 0.1 的二进制近似值原样转成 BigDecimal
        // 得到 0.1000000000000000055511151231257827021181583404541015625
        System.out.println("new BigDecimal(0.1): " + new BigDecimal(0.1));
        // 输出：new BigDecimal(0.1): 0.1000000000000000055511151231257827021181583404541015625
        System.out.println("new BigDecimal(\"0.1\"): " + new BigDecimal("0.1"));
        // 输出：new BigDecimal("0.1"): 0.1
        // 规则：创建 BigDecimal 一律传字符串，或用 BigDecimal.valueOf(double)

        // =========================
        // 9. 面试坑：divide 必须指定舍入模式
        // =========================
        // 10 / 3 = 3.333... 无限小数，不指定舍入模式直接抛 ArithmeticException
        // BigDecimal d1 = new BigDecimal("10");
        // BigDecimal d2 = new BigDecimal("3");
        // d1.divide(d2);   // 报错：ArithmeticException: Non-terminating decimal expansion

        // 正确：指定 小数位数 + 舍入模式
        BigDecimal result = new BigDecimal("10").divide(new BigDecimal("3"), 2, RoundingMode.HALF_UP);
        System.out.println("10/3 保留2位: " + result);
        // 输出：10/3 保留2位: 3.33

        // =========================
        // 10. 面试坑：equals 与 scale 有关
        // =========================
        // BigDecimal 的 equals 要比较 scale（小数位数），所以 1.0 和 1.00 不相等
        // 数值比较必须用 compareTo
        BigDecimal m1 = new BigDecimal("0.1");
        BigDecimal m2 = new BigDecimal("0.10");
        System.out.println("compareTo相等: " + (m1.compareTo(m2) == 0));
        // 输出：compareTo相等: true
        System.out.println("equals相等: " + m1.equals(m2));
        // 输出：equals相等: false
        // 场景：判断两个金额是否相等用 compareTo == 0，不要用 equals

        // =========================
        // 11. 面试坑：RoundingMode 的选择
        // =========================
        // HALF_UP：四舍五入（银行收费/优惠券金额常用）
        // DOWN：直接截断（收手续费时对用户有利的方向）
        // CEILING：向上取整（永远往大）
        // FLOOR：向下取整（永远往小）
        // HALF_EVEN：银行家舍入（5 分位时往偶数靠，极少用）
        // 金额计算默认 HALF_UP，具体看业务规则
        BigDecimal d = new BigDecimal("2.5");
        System.out.println("HALF_UP: " + d.setScale(0, RoundingMode.HALF_UP));
        // 输出：HALF_UP: 3
        System.out.println("DOWN: " + d.setScale(0, RoundingMode.DOWN));
        // 输出：DOWN: 2
        System.out.println("CEILING: " + d.setScale(0, RoundingMode.CEILING));
        // 输出：CEILING: 3
    }
}