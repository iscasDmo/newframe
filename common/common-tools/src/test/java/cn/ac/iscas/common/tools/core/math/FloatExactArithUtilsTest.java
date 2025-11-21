package cn.ac.iscas.common.tools.core.math;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2025/11/18 10:36
 */

public class FloatExactArithUtilsTest {
    @Test
    public void testAdd() {
        System.out.println("---------FloatExactArithUtils精确计算float加法 begin----------");
        double data1 = 0.01;
        double data2 = 0.05;
        System.out.printf("不精确计算的结果：%f%n", (data1 + data2));
        double result = FloatExactArithUtils.add(data1, data2);
        System.out.printf("精确计算的结果：%f%n", result);
        Assertions.assertEquals(0.06, result, 0);
        System.out.println("---------FloatExactArithUtils精确计算float加法 end----------");

    }

    @Test
    public void testSub() {
        System.out.println("---------FloatExactArithUtils精确计算float减法 begin----------");
        double data1 = 0.051;
        double data2 = 0.01;
        System.out.printf("不精确计算的结果：%f%n", (data1 - data2));
        double result = FloatExactArithUtils.subtract(data1, data2);
        System.out.printf("精确计算的结果：%f%n", result);
        Assertions.assertEquals(0.041, result, 0);
        System.out.println("---------FloatExactArithUtils精确计算float减法 end----------");

    }

    @Test
    public void testMultiply() {
        System.out.println("---------FloatExactArithUtils精确计算float乘法 begin----------");
        double data1 = 0.051;
        double data2 = 0.01;
        System.out.printf("不精确计算的结果：%f%n", (data1 * data2));
        double result = FloatExactArithUtils.multiply(data1, data2);
        System.out.printf("精确计算的结果：%f%n", result);
        Assertions.assertEquals(0.00051, result, 0);
        System.out.println("---------FloatExactArithUtils精确计算float乘法 end----------");
    }

    @Test
    public void testDivide() {
        System.out.println("---------FloatExactArithUtils精确计算float除法 begin----------");
        double data1 = 0.051;
        double data2 = 0.01;
        System.out.printf("不精确计算的结果：%f%n", (data1 / data2));
        double result = FloatExactArithUtils.divide(data1, data2, 1);
        System.out.printf("精确计算的结果：%f%n", result);
        Assertions.assertEquals(5.1, result, 0);
        System.out.println("---------FloatExactArithUtils精确计算float除法 end----------");
    }

    @Test
    public void testBigDecimal() {
        System.out.println("---------BigDecimal精确计算 begin----------");
        double d = 0.999;
        BigDecimal b1 = BigDecimal.valueOf(d);
        BigDecimal b2 = new BigDecimal("0.999");
        BigDecimal b3 = new BigDecimal(d);
        System.out.printf("BigDecimal.valueOf(double d)的结果：%s\n", b1.toString() );
        System.out.printf("new BigDecimal(String d)的结果：%s\n", b2.toString() );
        System.out.printf("new BigDecimal(double d)的结果：%s\n", b3.toString() );
        System.out.println("---------BigDecimal精确计算 end----------");

    }
}
