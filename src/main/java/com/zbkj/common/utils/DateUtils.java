package com.zbkj.common.utils;

import lombok.extern.slf4j.Slf4j;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 日期处理工具类
 * 提供常用的日期格式化、解析、计算等功能
 *
 * @author system
 * @since 1.0.0
 */
@Slf4j
public class DateUtils {

    // 常用日期格式
    public static final String PATTERN_DATETIME = "yyyy-MM-dd HH:mm:ss";
    public static final String PATTERN_DATE = "yyyy-MM-dd";
    public static final String PATTERN_MONTH = "yyyy-MM";
    public static final String PATTERN_YEAR = "yyyy";
    public static final String PATTERN_MONTH_DAY = "MM-dd";
    public static final String PATTERN_TIME = "HH:mm:ss";
    public static final String PATTERN_DATETIME_COMPACT = "yyyyMMddHHmmss";
    public static final String PATTERN_DATE_COMPACT = "yyyyMMdd";
    public static final String PATTERN_TIME_COMPACT = "HHmmss";
    public static final String PATTERN_DATE_CHINESE = "yyyy年MM月dd日";
    public static final String PATTERN_MONTH_CHINESE = "yyyy年MM月";
    public static final String PATTERN_YEAR_CHINESE = "yyyy年";
    public static final String PATTERN_MONTH_DAY_CHINESE = "MM月dd日";

    // 常用日期格式化器
    public static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_DATETIME);
    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_DATE);
    private static final DateTimeFormatter MONTH_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_MONTH);
    private static final DateTimeFormatter YEAR_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_YEAR);
    private static final DateTimeFormatter MONTH_DAY_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_MONTH_DAY);
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_TIME);
    private static final DateTimeFormatter DATETIME_COMPACT_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_DATETIME_COMPACT);
    private static final DateTimeFormatter DATE_COMPACT_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_DATE_COMPACT);
    private static final DateTimeFormatter TIME_COMPACT_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_TIME_COMPACT);
    private static final DateTimeFormatter DATE_CHINESE_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_DATE_CHINESE);
    private static final DateTimeFormatter MONTH_CHINESE_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_MONTH_CHINESE);
    private static final DateTimeFormatter YEAR_CHINESE_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_YEAR_CHINESE);
    private static final DateTimeFormatter MONTH_DAY_CHINESE_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_MONTH_DAY_CHINESE);

    /**
     * 获取当前日期时间
     *
     * @return 当前日期时间字符串 (yyyy-MM-dd HH:mm:ss)
     */
    public static String getCurrentDateTime() {
        return LocalDateTime.now().format(DATETIME_FORMATTER);
    }

    /**
     * 获取当前日期
     *
     * @return 当前日期字符串 (yyyy-MM-dd)
     */
    public static String getCurrentDate() {
        return LocalDate.now().format(DATE_FORMATTER);
    }

    /**
     * 获取当前日期
     *
     * @return 当前日期字符串 (yyyy-MM)
     */
    public static String getCurrentDateMonth() {
        return LocalDate.now().format(MONTH_FORMATTER);
    }


    /**
     * 获取当前日期
     *
     * @return 当前日期字符串 (yyyy)
     */
    public static String getCurrentDateYear() {
        return LocalDate.now().format(YEAR_FORMATTER);
    }

    /**
     * 获取当前日期的中文格式
     *
     * @return 当前日期字符串 (yyyy年MM月dd日)
     */
    public static String getCurrentDateChinese() {
        return LocalDate.now().format(DATE_CHINESE_FORMATTER);
    }

    public static String getCurrentDateChinese(String date) {
        try {
            return formatDateChinese(LocalDate.parse(date, DATE_FORMATTER));
        } catch (Exception e) {
            log.error("获取当前日期的中文格式失败", e);
        }
        return "";
    }

    /**
     * 获取当前日期的中文格式
     *
     * @return 当前日期字符串 (yyyy年MM月)
     */
    public static String getCurrentMonthChinese() {
        return LocalDate.now().format(MONTH_CHINESE_FORMATTER);
    }

    public static String getCurrentMonthChinese(String date) {
        try {
            return LocalDate.parse(date, DATE_FORMATTER).format(MONTH_CHINESE_FORMATTER);
        } catch (Exception e) {
            log.error("获取当前日期的中文格式失败", e);
        }
        return "";
    }

    /**
     * 获取当前日期的中文格式
     *
     * @return 当前日期字符串 (yyyy年)
     */
    public static String getCurrentYearChinese() {
        return LocalDate.now().format(YEAR_CHINESE_FORMATTER);
    }

    public static String getCurrentYearChinese(String date) {
        try {
            return LocalDate.parse(date, DATE_FORMATTER).format(YEAR_CHINESE_FORMATTER);
        } catch (Exception e) {
            log.error("获取当前日期的中文格式失败", e);
        }
        return "";
    }

    /**
     * 格式化日期为中文格式
     *
     * @param date 日期
     * @return 中文格式的日期字符串 (yyyy年MM月dd日)
     */
    public static String formatDateChinese(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.format(DATE_CHINESE_FORMATTER);
    }

    /**
     * 格式化日期时间为中文格式
     *
     * @param dateTime 日期时间
     * @return 中文格式的日期字符串 (yyyy年MM月dd日)
     */
    public static String formatDateChinese(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.format(DATE_CHINESE_FORMATTER);
    }

    /**
     * 将完整日期格式转换为月日格式
     *
     * @param dateStr 完整日期字符串 (yyyy-MM-dd)
     * @return 月日格式字符串 (MM-dd)，如果解析失败返回null
     */
    public static String parseDateMonthDayChinese(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }

        try {
            // 解析完整日期格式 (yyyy-MM-dd)
            LocalDate parsedDate = LocalDate.parse(dateStr, DATE_FORMATTER);
            return parsedDate.format(MONTH_DAY_CHINESE_FORMATTER);
        } catch (Exception e) {
            // 如果解析失败，返回null
            return null;
        }
    }

    /**
     * 将完整日期格式转换为月日格式
     *
     * @param dateStr 完整日期字符串 (yyyy-MM-dd)
     * @return 月日格式字符串 (MM-dd)，如果解析失败返回null
     */
    public static String parseDateMonthDay(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }

        try {
            // 解析完整日期格式 (yyyy-MM-dd)
            LocalDate parsedDate = LocalDate.parse(dateStr, DATE_FORMATTER);
            return parsedDate.format(MONTH_DAY_FORMATTER);
        } catch (Exception e) {
            // 如果解析失败，返回null
            return null;
        }
    }

    /**
     * 解析中文格式的日期字符串
     *
     * @param dateStr 中文格式的日期字符串 (yyyy年MM月dd日)
     * @return LocalDate对象
     */
    public static LocalDate parseDateChinese(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        return LocalDate.parse(dateStr, DATE_CHINESE_FORMATTER);
    }

    /**
     * 解析中文格式的日期字符串
     *
     * @param dateStr 中文格式的日期字符串 (yyyy年MM月)
     * @return LocalDate对象
     */
    public static LocalDate parseMonthChinese(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        return LocalDate.parse(dateStr, MONTH_CHINESE_FORMATTER);
    }

    /**
     * 解析中文格式的日期字符串
     *
     * @param dateStr 中文格式的日期字符串 (yyyy年)
     * @return LocalDate对象
     */
    public static LocalDate parseYearChinese(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        return LocalDate.parse(dateStr, YEAR_CHINESE_FORMATTER);
    }

    /**
     * 获取当前时间
     *
     * @return 当前时间字符串 (HH:mm:ss)
     */
    public static String getCurrentTime() {
        return LocalTime.now().format(TIME_FORMATTER);
    }

    /**
     * 获取当前时间戳
     *
     * @return 当前时间戳（毫秒）
     */
    public static long getCurrentTimestamp() {
        return System.currentTimeMillis();
    }

    /**
     * 格式化日期时间
     *
     * @param dateTime 日期时间
     * @param pattern  格式模式
     * @return 格式化后的字符串
     */
    public static String format(LocalDateTime dateTime, String pattern) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 格式化日期
     *
     * @param date    日期
     * @param pattern 格式模式
     * @return 格式化后的字符串
     */
    public static String format(LocalDate date, String pattern) {
        if (date == null) {
            return null;
        }
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 格式化时间
     *
     * @param time    时间
     * @param pattern 格式模式
     * @return 格式化后的字符串
     */
    public static String format(LocalTime time, String pattern) {
        if (time == null) {
            return null;
        }
        return time.format(DateTimeFormatter.ofPattern(pattern));
    }

    public static String format(Date date) {
        return format(date, DateUtils.PATTERN_DATETIME);
    }

    public static String format(Date date, String pattern) {
        LocalDateTime localDateTime = DateUtils.toLocalDateTime(date);
        return DateUtils.format(localDateTime, pattern);
    }


    /**
     * 解析日期时间字符串
     *
     * @param dateTimeStr 日期时间字符串
     * @param pattern     格式模式
     * @return LocalDateTime对象
     */
    public static LocalDateTime parseDateTime(String dateTimeStr, String pattern) {
        if (dateTimeStr == null || dateTimeStr.trim().isEmpty()) {
            return null;
        }
        return LocalDateTime.parse(dateTimeStr, DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 解析日期字符串
     *
     * @param dateStr 日期字符串
     * @param pattern 格式模式
     * @return LocalDate对象
     */
    public static LocalDate parseDate(String dateStr, String pattern) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        return LocalDate.parse(dateStr, DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 解析时间字符串
     *
     * @param timeStr 时间字符串
     * @param pattern 格式模式
     * @return LocalTime对象
     */
    public static LocalTime parseTime(String timeStr, String pattern) {
        if (timeStr == null || timeStr.trim().isEmpty()) {
            return null;
        }
        return LocalTime.parse(timeStr, DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * Date转LocalDateTime
     *
     * @param date Date对象
     * @return LocalDateTime对象
     */
    public static LocalDateTime toLocalDateTime(Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    /**
     * Date转LocalDate
     *
     * @param date Date对象
     * @return LocalDate对象
     */
    public static LocalDate toLocalDate(Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    /**
     * LocalDateTime转Date
     *
     * @param localDateTime LocalDateTime对象
     * @return Date对象
     */
    public static Date toDate(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * LocalDate转Date
     *
     * @param localDate LocalDate对象
     * @return Date对象
     */
    public static Date toDate(LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    /**
     * Date转LocalTime
     *
     * @param date Date对象
     * @return LocalTime对象
     */
    public static LocalTime toLocalTime(Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalTime();
    }

    /**
     * Date转TIME_FORMATTER格式时间字符串
     *
     * @param date Date对象
     * @return 时间字符串 (HH:mm:ss)
     */
    public static String toTimeString(Date date) {
        if (date == null) {
            return null;
        }
        LocalTime localTime = toLocalTime(date);
        return localTime.format(TIME_FORMATTER);
    }

    /**
     * Date转中文月日时间格式
     *
     * @param date Date对象
     * @return 中文格式的月日时间字符串 (M月d号 HH:mm)
     */
    public static String toChineseMonthDayTime(Date date) {
        if (date == null) {
            return null;
        }
        LocalDateTime localDateTime = toLocalDateTime(date);
        return localDateTime.format(DateTimeFormatter.ofPattern("M月d号 HH:mm"));
    }

    /**
     * 时间戳转LocalDateTime
     *
     * @param timestamp 时间戳（毫秒）
     * @return LocalDateTime对象
     */
    public static LocalDateTime fromTimestamp(long timestamp) {
        return Instant.ofEpochMilli(timestamp).atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    /**
     * LocalDateTime转时间戳
     *
     * @param localDateTime LocalDateTime对象
     * @return 时间戳（毫秒）
     */
    public static long toTimestamp(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return 0L;
        }
        return localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    /**
     * 计算两个日期之间的天数差
     *
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @return 天数差
     */
    public static long daysBetween(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return 0L;
        }
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    /**
     * 计算两个日期时间之间的天数差
     *
     * @param startDateTime 开始日期时间
     * @param endDateTime   结束日期时间
     * @return 天数差
     */
    public static long daysBetween(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        if (startDateTime == null || endDateTime == null) {
            return 0L;
        }
        return ChronoUnit.DAYS.between(startDateTime, endDateTime);
    }

    /**
     * 计算两个日期时间之间的小时差
     *
     * @param startDateTime 开始日期时间
     * @param endDateTime   结束日期时间
     * @return 小时差
     */
    public static long hoursBetween(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        if (startDateTime == null || endDateTime == null) {
            return 0L;
        }
        return ChronoUnit.HOURS.between(startDateTime, endDateTime);
    }

    /**
     * 计算两个日期时间之间的分钟差
     *
     * @param startDateTime 开始日期时间
     * @param endDateTime   结束日期时间
     * @return 分钟差
     */
    public static long minutesBetween(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        if (startDateTime == null || endDateTime == null) {
            return 0L;
        }
        return ChronoUnit.MINUTES.between(startDateTime, endDateTime);
    }

    /**
     * 获取指定日期的开始时间（00:00:00）
     *
     * @param date 日期
     * @return 开始时间
     */
    public static LocalDateTime getStartOfDay(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.atStartOfDay();
    }

    /**
     * 获取指定日期的结束时间（23:59:59.999999999）
     *
     * @param date 日期
     * @return 结束时间
     */
    public static LocalDateTime getEndOfDay(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.atTime(LocalTime.MAX);
    }

    /**
     * 获取指定月份的第一天
     *
     * @param year  年份
     * @param month 月份
     * @return 月份第一天
     */
    public static LocalDate getFirstDayOfMonth(int year, int month) {
        return LocalDate.of(year, month, 1);
    }

    /**
     * 获取指定月份的最后一天
     *
     * @param year  年份
     * @param month 月份
     * @return 月份最后一天
     */
    public static LocalDate getLastDayOfMonth(int year, int month) {
        return LocalDate.of(year, month, 1).with(TemporalAdjusters.lastDayOfMonth());
    }

    /**
     * 获取指定月份的最后一天
     *
     * @param dateStr 日期
     * @return 月份最后一天
     */
    public static LocalDate getLastDayOfMonth(String dateStr) {
        LocalDate parsedDate = LocalDate.parse(dateStr, DATE_FORMATTER);
        return LocalDate.of(parsedDate.getYear(), parsedDate.getMonth(), 1).with(TemporalAdjusters.lastDayOfMonth());
    }

    /**
     * 获取当前月份的第一天
     *
     * @return 当前月份第一天
     */
    public static LocalDate getFirstDayOfCurrentMonth() {
        return LocalDate.now().with(TemporalAdjusters.firstDayOfMonth());
    }

    /**
     * 获取当前月份的最后一天
     *
     * @return 当前月份最后一天
     */
    public static LocalDate getLastDayOfCurrentMonth() {
        return LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
    }

    /**
     * 判断是否为同一天
     *
     * @param dateTime1 日期时间1
     * @param dateTime2 日期时间2
     * @return 是否为同一天
     */
    public static boolean isSameDay(LocalDateTime dateTime1, LocalDateTime dateTime2) {
        if (dateTime1 == null || dateTime2 == null) {
            return false;
        }
        return dateTime1.toLocalDate().equals(dateTime2.toLocalDate());
    }

    /**
     * 判断是否为今天
     *
     * @param dateTime 日期时间
     * @return 是否为今天
     */
    public static boolean isToday(LocalDateTime dateTime) {
        if (dateTime == null) {
            return false;
        }
        return dateTime.toLocalDate().equals(LocalDate.now());
    }

    /**
     * 判断是否为昨天
     *
     * @param dateTime 日期时间
     * @return 是否为昨天
     */
    public static boolean isYesterday(LocalDateTime dateTime) {
        if (dateTime == null) {
            return false;
        }
        return dateTime.toLocalDate().equals(LocalDate.now().minusDays(1));
    }

    /**
     * 判断是否为明天
     *
     * @param dateTime 日期时间
     * @return 是否为明天
     */
    public static boolean isTomorrow(LocalDateTime dateTime) {
        if (dateTime == null) {
            return false;
        }
        return dateTime.toLocalDate().equals(LocalDate.now().plusDays(1));
    }

    /**
     * 获取年龄
     *
     * @param birthDate 出生日期
     * @return 年龄
     */
    public static int getAge(LocalDate birthDate) {
        if (birthDate == null) {
            return 0;
        }
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    /**
     * 获取友好的时间显示
     *
     * @param dateTime 日期时间
     * @return 友好的时间字符串
     */
    public static String getFriendlyTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "";
        }

        LocalDateTime now = LocalDateTime.now();
        long minutes = ChronoUnit.MINUTES.between(dateTime, now);

        if (minutes < 1) {
            return "刚刚";
        } else if (minutes < 60) {
            return minutes + "分钟前";
        } else if (minutes < 1440) { // 24小时
            long hours = minutes / 60;
            return hours + "小时前";
        } else if (minutes < 43200) { // 30天
            long days = minutes / 1440;
            return days + "天前";
        } else {
            return format(dateTime, PATTERN_DATE);
        }
    }

    /**
     * 获取星期几
     *
     * @param date 日期
     * @return 星期几（中文）
     */
    public static String getDayOfWeek(LocalDate date) {
        if (date == null) {
            return "";
        }
        String[] weekDays = {"星期一", "星期二", "星期三", "星期四", "星期五", "星期六", "星期日"};
        return weekDays[date.getDayOfWeek().getValue() - 1];
    }

    /**
     * 获取星期几
     *
     * @param date 日期
     * @return 星期几（中文）
     */
    public static String getDayNumOfWeek(LocalDate date) {
        if (date == null) {
            return "";
        }
        String[] weekDays = {"1", "2", "3", "4", "5", "6", "7"};
        return weekDays[date.getDayOfWeek().getValue() - 1];
    }

    /**
     * 获取当前星期几
     *
     * @return 当前星期几（中文）
     */
    public static String getCurrentDayOfWeek() {
        return getDayOfWeek(LocalDate.now());
    }

    /**
     * 判断是否为工作日（周一到周五）
     *
     * @param date 日期
     * @return 是否为工作日
     */
    public static boolean isWorkday(LocalDate date) {
        if (date == null) {
            return false;
        }
        int dayOfWeek = date.getDayOfWeek().getValue();
        return dayOfWeek >= 1 && dayOfWeek <= 5;
    }

    /**
     * 判断是否为周末
     *
     * @param date 日期
     * @return 是否为周末
     */
    public static boolean isWeekend(LocalDate date) {
        if (date == null) {
            return false;
        }
        int dayOfWeek = date.getDayOfWeek().getValue();
        return dayOfWeek == 6 || dayOfWeek == 7;
    }

    /**
     * 获取指定日期前后N天的日期
     *
     * @param date 指定日期
     * @param days 天数（正数为后N天，负数为前N天）
     * @return 计算后的日期
     */
    public static LocalDate addDays(LocalDate date, long days) {
        if (date == null) {
            return null;
        }
        return date.plusDays(days);
    }

    /**
     * 获取指定日期时间前后N天的日期时间
     *
     * @param dateTime 指定日期时间
     * @param days     天数（正数为后N天，负数为前N天）
     * @return 计算后的日期时间
     */
    public static LocalDateTime addDays(LocalDateTime dateTime, long days) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.plusDays(days);
    }

    /**
     * 获取指定日期时间前后N小时的日期时间
     *
     * @param dateTime 指定日期时间
     * @param hours    小时数（正数为后N小时，负数为前N小时）
     * @return 计算后的日期时间
     */
    public static LocalDateTime addHours(LocalDateTime dateTime, long hours) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.plusHours(hours);
    }

    /**
     * 获取指定日期时间前后N分钟的日期时间
     *
     * @param dateTime 指定日期时间
     * @param minutes  分钟数（正数为后N分钟，负数为前N分钟）
     * @return 计算后的日期时间
     */
    public static LocalDateTime addMinutes(LocalDateTime dateTime, long minutes) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.plusMinutes(minutes);
    }

    // ==================== 日历相关功能 ====================

    /**
     * 生成指定年月的日历数据
     *
     * @param year  年份
     * @param month 月份
     * @return 日历月份信息
     */
    public static CalendarMonth getCalendarMonth(int year, int month) {
        return new CalendarMonth(year, month);
    }

    /**
     * 获取当前月份的日历数据
     *
     * @return 当前月份日历信息
     */
    public static CalendarMonth getCurrentCalendarMonth() {
        LocalDate now = LocalDate.now();
        return new CalendarMonth(now.getYear(), now.getMonthValue());
    }

    /**
     * 生成日历天数列表
     *
     * @param year  年份
     * @param month 月份
     * @return 日历天数列表
     */
    private static List<CalendarDay> generateCalendarDays(int year, int month) {
        List<CalendarDay> days = new ArrayList<>();

        LocalDate firstDayOfMonth = LocalDate.of(year, month, 1);
        LocalDate lastDayOfMonth = LocalDate.of(year, month, 1).with(TemporalAdjusters.lastDayOfMonth());

        // 获取日历开始日期（包含上个月的日期）- 以周日为每周第一天
        LocalDate calendarStart = firstDayOfMonth.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));

        // 获取日历结束日期（包含下个月的日期）- 以周六为每周最后一天
        LocalDate calendarEnd = lastDayOfMonth.with(TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY));

        LocalDate currentDate = calendarStart;
        while (!currentDate.isAfter(calendarEnd)) {
            boolean isCurrentMonth = currentDate.getMonthValue() == month && currentDate.getYear() == year;
            days.add(new CalendarDay(currentDate, isCurrentMonth));
            currentDate = currentDate.plusDays(1);
        }

        return days;
    }

    /**
     * 获取指定日期所在周的日历数据
     *
     * @param date 指定日期
     * @return 该周的日历天数列表
     */
    public static List<CalendarDay> getCalendarWeek(LocalDate date) {
        if (date == null) {
            date = LocalDate.now();
        }

        List<CalendarDay> weekDays = new ArrayList<>();
        LocalDate weekStart = date.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));

        for (int i = 0; i < 7; i++) {
            LocalDate dayDate = weekStart.plusDays(i);
            weekDays.add(new CalendarDay(dayDate, true));
        }

        return weekDays;
    }

    /**
     * 获取当前周的日历数据
     *
     * @return 当前周的日历天数列表
     */
    public static List<CalendarDay> getCurrentCalendarWeek() {
        return getCalendarWeek(LocalDate.now());
    }

    /**
     * 获取指定日期前后N周的日历数据
     *
     * @param date  指定日期
     * @param weeks 周数（正数为后N周，负数为前N周）
     * @return 该周的日历天数列表
     */
    public static List<CalendarDay> getCalendarWeek(LocalDate date, int weeks) {
        if (date == null) {
            date = LocalDate.now();
        }

        LocalDate targetDate = date.plusWeeks(weeks);
        return getCalendarWeek(targetDate);
    }

    /**
     * 获取指定年月的所有工作日
     *
     * @param year  年份
     * @param month 月份
     * @return 工作日列表
     */
    public static List<LocalDate> getWorkdays(int year, int month) {
        List<LocalDate> workdays = new ArrayList<>();
        LocalDate firstDay = LocalDate.of(year, month, 1);
        LocalDate lastDay = LocalDate.of(year, month, 1).with(TemporalAdjusters.lastDayOfMonth());

        LocalDate current = firstDay;
        while (!current.isAfter(lastDay)) {
            if (isWorkday(current)) {
                workdays.add(current);
            }
            current = current.plusDays(1);
        }

        return workdays;
    }

    /**
     * 获取指定年月的所有周末
     *
     * @param month 月份
     * @return 周末列表
     */
    public static List<LocalDate> getWeekends(int year, int month) {
        List<LocalDate> weekends = new ArrayList<>();
        LocalDate firstDay = LocalDate.of(year, month, 1);
        LocalDate lastDay = LocalDate.of(year, month, 1).with(TemporalAdjusters.lastDayOfMonth());

        LocalDate current = firstDay;
        while (!current.isAfter(lastDay)) {
            if (isWeekend(current)) {
                weekends.add(current);
            }
            current = current.plusDays(1);
        }

        return weekends;
    }

    /**
     * 获取指定日期是当月的第几周
     *
     * @param date 指定日期
     * @return 周数（1-6）
     */
    public static int getWeekOfMonth(LocalDate date) {
        if (date == null) {
            return 0;
        }

        LocalDate firstDayOfMonth = date.with(TemporalAdjusters.firstDayOfMonth());
        LocalDate firstMondayOfMonth = firstDayOfMonth.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));

        if (firstMondayOfMonth.isAfter(firstDayOfMonth)) {
            firstMondayOfMonth = firstMondayOfMonth.minusWeeks(1);
        }

        long weeks = ChronoUnit.WEEKS.between(firstMondayOfMonth, date);
        return (int) (weeks + 1);
    }

    /**
     * 获取指定日期是当年的第几周
     *
     * @param date 指定日期
     * @return 周数
     */
    public static int getWeekOfYear(LocalDate date) {
        if (date == null) {
            return 0;
        }
        return date.get(WeekFields.ISO.weekOfYear());
    }

    /**
     * 获取指定日期是当年的第几周（以周一为每周第一天）
     *
     * @param date 指定日期
     * @return 周数
     */
    public static int getWeekOfYearWithMonday(LocalDate date) {
        if (date == null) {
            return 0;
        }
        return date.get(WeekFields.of(DayOfWeek.MONDAY, 1).weekOfYear());
    }

    /**
     * 获取指定日期所在周的开始日期（周日）
     *
     * @param date 指定日期
     * @return 周开始日期
     */
    public static LocalDate getWeekStart(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));
    }

    /**
     * 获取指定日期所在周的结束日期（周六）
     *
     * @param date 指定日期
     * @return 周结束日期
     */
    public static LocalDate getWeekEnd(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.with(TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY));
    }

    /**
     * 获取指定日期所在月的所有周
     *
     * @param year  年份
     * @param month 月份
     * @return 该月的所有周列表
     */
    public static List<List<LocalDate>> getWeeksOfMonth(int year, int month) {
        List<List<LocalDate>> weeks = new ArrayList<>();
        LocalDate firstDay = LocalDate.of(year, month, 1);
        LocalDate lastDay = LocalDate.of(year, month, 1).with(TemporalAdjusters.lastDayOfMonth());

        LocalDate weekStart = getWeekStart(firstDay);
        LocalDate weekEnd = getWeekEnd(lastDay);

        LocalDate current = weekStart;
        while (!current.isAfter(weekEnd)) {
            List<LocalDate> week = new ArrayList<>();
            for (int i = 0; i < 7; i++) {
                week.add(current.plusDays(i));
            }
            weeks.add(week);
            current = current.plusWeeks(1);
        }

        return weeks;
    }

    /**
     * 判断是否为闰年
     *
     * @param year 年份
     * @return 是否为闰年
     */
    public static boolean isLeapYear(int year) {
        return Year.of(year).isLeap();
    }

    /**
     * 获取指定年月的天数
     *
     * @param year  年份
     * @param month 月份
     * @return 天数
     */
    public static int getDaysInMonth(int year, int month) {
        return YearMonth.of(year, month).lengthOfMonth();
    }

    /**
     * 获取指定年份的天数
     *
     * @param year 年份
     * @return 天数（365或366）
     */
    public static int getDaysInYear(int year) {
        return Year.of(year).length();
    }

    public static List<LocalDate> getWeekdayDatesOfYear(int year, DayOfWeek targetDay) {
        LocalDate firstDay = LocalDate.of(year, 1, 1);
        LocalDate firstTarget = firstDay.with(TemporalAdjusters.nextOrSame(targetDay));

        List<LocalDate> result = new ArrayList<>();
        for (LocalDate d = firstTarget; d.getYear() == year; d = d.plusWeeks(1)) {
            result.add(d);
        }
        return result;
    }

    public static List<LocalDate> getWeekdayDatesWithinOneYear(LocalDate startInclusive, DayOfWeek targetDay) {
        LocalDate endExclusive = startInclusive.plusYears(1);
        LocalDate firstTarget = startInclusive.with(TemporalAdjusters.nextOrSame(targetDay));

        List<LocalDate> result = new ArrayList<>();
        for (LocalDate d = firstTarget; d.isBefore(endExclusive); d = d.plusWeeks(1)) {
            result.add(d);
        }
        return result;
    }

    public static List<String> getWeekdayDateStringsWithinOneYear(LocalDate startInclusive, DayOfWeek targetDay, String pattern) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern(pattern);
        List<String> out = new ArrayList<>();
        for (LocalDate d : getWeekdayDatesWithinOneYear(startInclusive, targetDay)) {
            out.add(d.format(fmt));
        }
        return out;
    }

    /**
     * 获取指定日期之前的size天日期字符串列表
     *
     * @param dateStr 指定日期字符串 (yyyy-MM-dd)，如果为null则使用当前日期
     * @param size    天数
     * @return 从指定日期开始往前推size天的日期字符串列表 (yyyy-MM-dd)
     */
    public static List<String> getDateStringsBeforeCurrent(String dateStr, int size) {
        List<String> dateStrings = new ArrayList<>();
        LocalDate baseDate;

        if (dateStr == null || dateStr.trim().isEmpty()) {
            // 如果没有指定日期，使用当前日期
            baseDate = LocalDate.now();
        } else {
            try {
                // 解析指定的日期
                baseDate = LocalDate.parse(dateStr, DATE_FORMATTER);
            } catch (Exception e) {
                // 如果解析失败，使用当前日期
                baseDate = LocalDate.now();
            }
        }

        for (int i = 0; i < size; i++) {
            dateStrings.add(baseDate.minusDays(i).format(DATE_FORMATTER));
        }

        return dateStrings;
    }

    /**
     * 获取指定日期之前的size个月份字符串列表
     *
     * @param dateStr 指定日期字符串 (yyyy-MM-dd)，如果为null则使用当前日期
     * @param size    月数
     * @return 从指定日期开始往前推size个月的月份字符串列表 (yyyy-MM)
     */
    public static List<String> getMonthStringsBeforeCurrent(String dateStr, int size) {
        List<String> dateStrings = new ArrayList<>();
        LocalDate baseDate;

        if (dateStr == null || dateStr.trim().isEmpty()) {
            // 如果没有指定日期，使用当前日期
            baseDate = LocalDate.now();
        } else {
            try {
                // 解析指定的日期
                baseDate = LocalDate.parse(dateStr, DATE_FORMATTER);
            } catch (Exception e) {
                // 如果解析失败，使用当前日期
                baseDate = LocalDate.now();
            }
        }

        for (int i = 0; i < size; i++) {
            dateStrings.add(baseDate.minusMonths(i).format(MONTH_FORMATTER));
        }

        return dateStrings;
    }

    /**
     * 获取指定日期之前的size个年份字符串列表
     *
     * @param dateStr 指定日期字符串 (yyyy-MM-dd)，如果为null则使用当前日期
     * @param size    年数
     * @return 从指定日期开始往前推size年的年份字符串列表 (yyyy)
     */
    public static List<String> getYearStringsBeforeCurrent(String dateStr, int size) {
        List<String> dateStrings = new ArrayList<>();
        LocalDate baseDate;

        if (dateStr == null || dateStr.trim().isEmpty()) {
            // 如果没有指定日期，使用当前日期
            baseDate = LocalDate.now();
        } else {
            try {
                // 解析指定的日期
                baseDate = LocalDate.parse(dateStr, DATE_FORMATTER);
            } catch (Exception e) {
                // 如果解析失败，使用当前日期
                baseDate = LocalDate.now();
            }
        }

        for (int i = 0; i < size; i++) {
            dateStrings.add(baseDate.minusYears(i).format(YEAR_FORMATTER));
        }

        return dateStrings;
    }

    // 打印日历格式
    private static void printCalendarDays(List<CalendarDay> days) {
        System.out.println("日  一  二  三  四  五  六");
        System.out.println("------------------------");

        int dayCount = 0;
        for (CalendarDay day : days) {
            if (dayCount % 7 == 0 && dayCount > 0) {
                System.out.println();
            }

            String dayStr = String.format("%2d", day.getDayOfMonth());
            if (!day.isCurrentMonth()) {
                dayStr = "  "; // 非当前月的日期显示为空
            } else if (day.isToday()) {
                dayStr = "【" + day.getDayOfMonth() + "】"; // 今天的日期用【】包围
            }

            System.out.print(dayStr + " ");
            dayCount++;
        }
        System.out.println();
    }

    /**
     * 生成订单过期时间
     * 格式为yyyyMMddHHmmss，设置为当前时间往后5分钟
     *
     * @return 过期时间字符串
     */
    public static String generateTimeExpire() {
        LocalDateTime expireTime = LocalDateTime.now().plusMinutes(5);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        return expireTime.format(formatter);
    }

    // 打印日历格式
    public static void main(String[] args) {
        CalendarMonth calendar = DateUtils.getCurrentCalendarMonth();
        printCalendarDays(calendar.getDays());
        calendar.getDays().forEach(day -> System.out.println(day.getDayOfMonth()));
    }

    public static String timeConsuming(Date start, Date end) {
        long l = end.getTime() - start.getTime();
        long day = l / (24 * 60 * 60 * 1000);
        long hour = (l / (60 * 60 * 1000) - day * 24);
        long min = ((l / (60 * 1000)) - day * 24 * 60 - hour * 60);
        long s = (l / 1000 - day * 24 * 60 * 60 - hour * 60 * 60 - min * 60);
        StringBuilder sb = new StringBuilder();
        if (day > 0) {
            sb.append(day).append("天");
        }
        if (hour > 0) {
            sb.append(hour).append("小时");
        }
        if (min > 0) {
            sb.append(min).append("分钟");
        }
        if (s > 0) {
            sb.append(s).append("秒");
        }
        return sb.toString();
    }

    /**
     * 日历日期信息类
     */
    public static class CalendarDay {
        private final LocalDate date;
        private final int dayOfMonth;
        private final int dayOfWeek;
        private final String dayOfWeekName;
        private final boolean isCurrentMonth;
        private final boolean isToday;
        private final boolean isWeekend;

        public CalendarDay(LocalDate date, boolean isCurrentMonth) {
            this.date = date;
            this.dayOfMonth = date.getDayOfMonth();
            this.dayOfWeek = date.getDayOfWeek().getValue();
            String[] weekDays = {"星期一", "星期二", "星期三", "星期四", "星期五", "星期六", "星期日"};
            this.dayOfWeekName = weekDays[date.getDayOfWeek().getValue() - 1];
            this.isCurrentMonth = isCurrentMonth;
            this.isToday = date.equals(LocalDate.now());
            int dayOfWeek = date.getDayOfWeek().getValue();
            this.isWeekend = dayOfWeek == 6 || dayOfWeek == 7;
        }

        // Getters
        public LocalDate getDate() {
            return date;
        }

        public int getDayOfMonth() {
            return dayOfMonth;
        }

        public int getDayOfWeek() {
            return dayOfWeek;
        }

        public String getDayOfWeekName() {
            return dayOfWeekName;
        }

        public boolean isCurrentMonth() {
            return isCurrentMonth;
        }

        public boolean isToday() {
            return isToday;
        }

        public boolean isWeekend() {
            return isWeekend;
        }
    }

    /**
     * 日历月份信息类
     */
    public static class CalendarMonth {
        private final int year;
        private final int month;
        private final LocalDate firstDayOfMonth;
        private final LocalDate lastDayOfMonth;
        private final List<CalendarDay> days;

        public CalendarMonth(int year, int month) {
            this.year = year;
            this.month = month;
            this.firstDayOfMonth = LocalDate.of(year, month, 1);
            this.lastDayOfMonth = LocalDate.of(year, month, 1).with(TemporalAdjusters.lastDayOfMonth());
            this.days = generateCalendarDays(year, month);
        }

        // Getters
        public int getYear() {
            return year;
        }

        public int getMonth() {
            return month;
        }

        public LocalDate getFirstDayOfMonth() {
            return firstDayOfMonth;
        }

        public LocalDate getLastDayOfMonth() {
            return lastDayOfMonth;
        }

        public List<CalendarDay> getDays() {
            return days;
        }
    }
} 