package cn.ac.iscas.common.tools.core.date;

import java.time.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.Locale;

/**
 * @author zhuquanwen

 * @date 2023/1/13 16:54
 */
class LocalDateTimeUtilsTest {

    /**
     * 测试字符串转为LocalDateTime
     * */
    @Test
    void parseLocalDateTime() {
        String dateTimeStr = "2021-10-11 12:11:12";
        LocalDateTime localDateTime = LocalDateTimeUtils.parseLocalDateTime(dateTimeStr);
        System.out.println(localDateTime);
        Assertions.assertNotNull(localDateTime);
    }

    /**
     * 测试字符串转为LocalDateTime，自定义格式化的串
     * */
    @Test
    void testParseLocalDateTime() {
        String dateTimeStr = "2021-10-11 12";
        LocalDateTime localDateTime = LocalDateTimeUtils.parseLocalDateTime(dateTimeStr, "yyyy-MM-dd HH");
        System.out.println(localDateTime);
        Assertions.assertNotNull(localDateTime);
    }

    /**
     * 测试字符串转为LocalDateTime
     * */
    @Test
    void testParseLocalDateTime1() {
        String dateTimeStr = "2021-10-11 12";
        LocalDateTime localDateTime = LocalDateTimeUtils.parseLocalDateTime(dateTimeStr, "yyyy-MM-dd HH", Locale.getDefault());
        System.out.println(localDateTime);
        Assertions.assertNotNull(localDateTime);

        LocalDateTime localDateTime2 = LocalDateTimeUtils.parseLocalDateTime(dateTimeStr, "yyyy-MM-dd HH", Locale.US);
        System.out.println(localDateTime2);
        Assertions.assertNotNull(localDateTime2);

    }

    /**
     * 测试字符串转为LocalDate
     * */
    @Test
    void parseLocalDate() {
        String dateStr = "2021-10-11";
        LocalDate localDate = LocalDateTimeUtils.parseLocalDate(dateStr);
        System.out.println(localDate);
        Assertions.assertNotNull(localDate);
    }

    /**
     * 测试字符串转为LocalDate，自定义格式化的串
     * */
    @Test
    void testParseLocalDate() {
        String dateStr = "2021-10.11";
        LocalDate localDate = LocalDateTimeUtils.parseLocalDate(dateStr, "yyyy-MM.dd");
        System.out.println(localDate);
        Assertions.assertNotNull(localDate);
    }

    /**
     * 测试字符串转为LocalDate
     * */
    @Test
    void testParseLocalDate1() {
        String dateStr = "2021-10.11";
        LocalDate localDate = LocalDateTimeUtils.parseLocalDate(dateStr, "yyyy-MM.dd", Locale.getDefault());
        System.out.println(localDate);
        Assertions.assertNotNull(localDate);

        LocalDate localDate2 = LocalDateTimeUtils.parseLocalDate(dateStr, "yyyy-MM.dd", Locale.US);
        System.out.println(localDate2);
        Assertions.assertNotNull(localDate2);

    }

    @Test
    void acquireMinutesBetween() {
        LocalDateTime start = LocalDateTime.of(LocalDate.of(2012, 12, 12), LocalTime.of(12, 14));
        LocalDateTime end = LocalDateTime.of(LocalDate.of(2012, 12, 12), LocalTime.of(12, 18));
        long time = LocalDateTimeUtils.acquireMinutesBetween(start, end);
        Assertions.assertEquals(time, 4L);
    }

    @Test
    void acquireMillisBetween() {
        LocalDateTime start = LocalDateTime.of(LocalDate.of(2012, 12, 12), LocalTime.of(12, 14));
        LocalDateTime end = LocalDateTime.of(LocalDate.of(2012, 12, 12), LocalTime.of(12, 18));
        long time = LocalDateTimeUtils.acquireMillisBetween(start, end);
        Assertions.assertEquals(time, 240000L);
    }

    /**
     * 测试时间毫秒数转为LocalDateTime
     * */
    @Test
    void testParseLocalDateTime2() {
        long l = LocalDateTime.now().toEpochSecond(ZoneOffset.ofHours(8)) * 1000L;
        LocalDateTime localDateTime = LocalDateTimeUtils.parseLocalDateTime(l);
        System.out.println(localDateTime);
        Assertions.assertNotNull(localDateTime);
    }

    /**
     * 测试时间毫秒数转为LocalDateTime
     * */
    @Test
    void testParseLocalDateTime3() {
        long l = LocalDateTime.now().toEpochSecond(ZoneOffset.ofHours(8)) * 1000L;
        LocalDateTime localDateTime = LocalDateTimeUtils.parseLocalDateTime(l, ZoneOffset.ofHours(3));
        System.out.println(localDateTime);
        Assertions.assertNotNull(localDateTime);
    }

    /**
     * 测试时间毫秒数转为LocalDate
     * */
    @Test
    void testParseLocalDate2() {
        long l = LocalDateTime.now().toEpochSecond(ZoneOffset.ofHours(8)) * 1000L;
        LocalDate localDate = LocalDateTimeUtils.parseLocalDate(l);
        System.out.println(localDate);
        Assertions.assertNotNull(localDate);
    }

    /**
     * 测试时间毫秒数转为LocalDate
     * */
    @Test
    void testParseLocalDate3() {
        long l = LocalDateTime.now().toEpochSecond(ZoneOffset.ofHours(8)) * 1000L;
        LocalDate localDate = LocalDateTimeUtils.parseLocalDate(l, ZoneOffset.ofHours(3));
        System.out.println(localDate);
        Assertions.assertNotNull(localDate);
    }

    @Test
    void format1() {
        LocalDateTime now = LocalDateTime.now();
        String format = LocalDateTimeUtils.format(now);
        System.out.println(format);
        Assertions.assertNotNull(format);
    }

    @Test
    void format2() {
        LocalDateTime now = LocalDateTime.now();
        String format = LocalDateTimeUtils.format(now, "yyyy-MM-dd HH:mm");
        System.out.println(format);
        Assertions.assertNotNull(format);
    }

    @Test
    void format3() {
        LocalDateTime now = LocalDateTime.now();
        String format = LocalDateTimeUtils.format(now, "yyyy-MM-dd HH:mm", Locale.getDefault());
        System.out.println(format);
        Assertions.assertNotNull(format);
    }

    @Test
    void format4() {
        LocalDate now = LocalDate.now();
        String format = LocalDateTimeUtils.format(now);
        System.out.println(format);
        Assertions.assertNotNull(format);
    }

    @Test
    void format5() {
        LocalDate now = LocalDate.now();
        String format = LocalDateTimeUtils.format(now, "yyyy-MM-dd");
        System.out.println(format);
        Assertions.assertNotNull(format);
    }

    @Test
    void format6() {
        LocalDate now = LocalDate.now();
        String format = LocalDateTimeUtils.format(now, "yyyy-MM-dd", Locale.getDefault());
        System.out.println(format);
        Assertions.assertNotNull(format);
    }

    @Test
    void toEpochMilli() {
        long epochMilli = LocalDateTimeUtils.toEpochMilli(LocalDateTime.now());
        System.out.println(epochMilli);
        Assertions.assertTrue(epochMilli > 0);
    }

    @Test
    void testToEpochMilli() {
        long epochMilli = LocalDateTimeUtils.toEpochMilli(LocalDate.now());
        System.out.println(epochMilli);
        Assertions.assertTrue(epochMilli > 0);
    }

    @Test
    void dateToLocalDateTime() {
        LocalDateTime x = LocalDateTimeUtils.dateToLocalDateTime(new Date());
        System.out.println(x);
        Assertions.assertNotNull(x);
    }

    @Test
    void dateToLocalDateTime2() {
        LocalDateTime x = LocalDateTimeUtils.dateToLocalDateTime(new Date(), ZoneId.of("GMT"));
        System.out.println(x);
        Assertions.assertNotNull(x);
    }

    @Test
    void dateToLocalDate() {
        LocalDate x = LocalDateTimeUtils.dateToLocalDate(new Date());
        System.out.println(x);
        Assertions.assertNotNull(x);
    }

    @Test
    void dateToLocalDate2() {
        LocalDate x = LocalDateTimeUtils.dateToLocalDate(new Date(), ZoneId.of("GMT"));
        System.out.println(x);
        Assertions.assertNotNull(x);
    }

    @Test
    void localDateTimeToDate() {
        Date x = LocalDateTimeUtils.localDateTimeToDate(LocalDateTime.now());
        System.out.println(x);
        Assertions.assertNotNull(x);
    }

    @Test
    void localDateTimeToDate2() {
        Date x = LocalDateTimeUtils.localDateTimeToDate(LocalDateTime.now(), ZoneId.of("GMT"));
        System.out.println(x);
        Assertions.assertNotNull(x);
    }


    @Test
    void localDateToDate() {
        Date x = LocalDateTimeUtils.localDateToDate(LocalDate.now());
        System.out.println(x);
        Assertions.assertNotNull(x);
    }

    @Test
    void localDateToDate2() {
        Date x = LocalDateTimeUtils.localDateToDate(LocalDate.now(), ZoneId.of("GMT"));
        System.out.println(x);
        Assertions.assertNotNull(x);
    }




}