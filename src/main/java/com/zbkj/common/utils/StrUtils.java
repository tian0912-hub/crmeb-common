package com.zbkj.common.utils;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.*;
import java.util.regex.Pattern;

/**
 * 字符串处理工具类
 * 包含常用的字符串转换和处理方法
 */
@Slf4j
public class StrUtils {


    public static final BigDecimal HUNDRED = BigDecimal.valueOf(100);
    public static final BigDecimal THOUSAND = BigDecimal.valueOf(1000);

    /**
     * 判断字符串是否为空或null
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * 判断字符串是否不为空
     */
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    /**
     * 判断字符串是否为空白（包括空格、制表符等）
     */
    public static boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * 判断字符串是否不为空白
     */
    public static boolean isNotBlank(String str) {
        return !isBlank(str);
    }

    public static String isBlank(String str, String defStr) {
        if(isBlank(str)) {
            return defStr;
        }
        return str;
    }
    public static Integer isBlank(Integer str, Integer defStr) {
        if(str == null) {
            return defStr;
        }
        return str;
    }

    /**
     * 去除字符串首尾空格，如果为null则返回null
     */
    public static String trim(String str) {
        return str == null ? null : str.trim();
    }

    /**
     * 去除字符串首尾空格，如果为null则返回空字符串
     */
    public static String trimToEmpty(String str) {
        return str == null ? "" : str.trim();
    }

    /**
     * 去除字符串首尾空格，如果为null或空则返回null
     */
    public static String trimToNull(String str) {
        String trimmed = trim(str);
        return isEmpty(trimmed) ? null : trimmed;
    }

    /**
     * 字符串转大写
     */
    public static String toUpperCase(String str) {
        return str == null ? null : str.toUpperCase();
    }

    /**
     * 字符串转小写
     */
    public static String toLowerCase(String str) {
        return str == null ? null : str.toLowerCase();
    }

    /**
     * 首字母大写
     */
    public static String capitalize(String str) {
        if (isEmpty(str)) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    /**
     * 首字母小写
     */
    public static String uncapitalize(String str) {
        if (isEmpty(str)) {
            return str;
        }
        return str.substring(0, 1).toLowerCase() + str.substring(1);
    }

    /**
     * 驼峰命名转下划线命名
     */
    public static String camelToUnderscore(String str) {
        if (isEmpty(str)) {
            return str;
        }
        return str.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
    }

    /**
     * 下划线命名转驼峰命名
     */
    public static String underscoreToCamel(String str) {
        if (isEmpty(str)) {
            return str;
        }
        StringBuilder result = new StringBuilder();
        boolean nextUpper = false;
        
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '_') {
                nextUpper = true;
            } else {
                if (nextUpper) {
                    result.append(Character.toUpperCase(c));
                    nextUpper = false;
                } else {
                    result.append(Character.toLowerCase(c));
                }
            }
        }
        return result.toString();
    }

    /**
     * 字符串反转
     */
    public static String reverse(String str) {
        if (str == null) {
            return null;
        }
        return new StringBuilder(str).reverse().toString();
    }

    /**
     * 重复字符串
     */
    public static String repeat(String str, int times) {
        if (str == null || times <= 0) {
            return "";
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < times; i++) {
            result.append(str);
        }
        return result.toString();
    }

    /**
     * 左填充字符串
     */
    public static String leftPad(String str, int length, char padChar) {
        if (str == null) {
            return null;
        }
        int pads = length - str.length();
        if (pads <= 0) {
            return str;
        }
        return repeat(String.valueOf(padChar), pads) + str;
    }

    /**
     * 右填充字符串
     */
    public static String rightPad(String str, int length, char padChar) {
        if (str == null) {
            return null;
        }
        int pads = length - str.length();
        if (pads <= 0) {
            return str;
        }
        return str + repeat(String.valueOf(padChar), pads);
    }

    /**
     * 字符串截取
     */
    public static String substring(String str, int start, int end) {
        if (str == null) {
            return null;
        }
        if (end < 0) {
            end = str.length() + end;
        }
        if (start < 0) {
            start = str.length() + start;
        }
        if (end > str.length()) {
            end = str.length();
        }
        if (start > end) {
            return "";
        }
        if (start < 0) {
            start = 0;
        }
        if (end < 0) {
            end = 0;
        }
        return str.substring(start, end);
    }

    /**
     * 字符串截取（从开始到指定长度）
     */
    public static String left(String str, int length) {
        if (str == null) {
            return null;
        }
        if (length < 0) {
            return "";
        }
        if (str.length() <= length) {
            return str;
        }
        return str.substring(0, length);
    }

    /**
     * 字符串截取（从末尾开始）
     */
    public static String right(String str, int length) {
        if (str == null) {
            return null;
        }
        if (length < 0) {
            return "";
        }
        if (str.length() <= length) {
            return str;
        }
        return str.substring(str.length() - length);
    }

    /**
     * 字符串分割
     */
    public static String[] split(String str, String delimiter) {
        if (str == null) {
            return null;
        }
        if (delimiter == null) {
            return new String[]{str};
        }
        return str.split(Pattern.quote(delimiter));
    }

    /**
     * 字符串分割并去除空白
     */
    public static List<String> splitAndTrim(String str, String delimiter) {
        if (str == null) {
            return new ArrayList<>();
        }
        String[] parts = split(str, delimiter);
        List<String> result = new ArrayList<>();
        for (String part : parts) {
            String trimmed = trim(part);
            if (isNotEmpty(trimmed)) {
                result.add(trimmed);
            }
        }
        return result;
    }

    /**
     * 字符串连接
     */
    public static String join(Collection<?> collection, String delimiter) {
        if (collection == null || collection.isEmpty()) {
            return "";
        }
        if (delimiter == null) {
            delimiter = "";
        }
        StringBuilder result = new StringBuilder();
        Iterator<?> iterator = collection.iterator();
        while (iterator.hasNext()) {
            result.append(iterator.next());
            if (iterator.hasNext()) {
                result.append(delimiter);
            }
        }
        return result.toString();
    }

    /**
     * 字符串连接（数组）
     */
    public static String join(Object[] array, String delimiter) {
        if (array == null || array.length == 0) {
            return "";
        }
        if (delimiter == null) {
            delimiter = "";
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            result.append(array[i]);
            if (i < array.length - 1) {
                result.append(delimiter);
            }
        }
        return result.toString();
    }

    /**
     * 字符串替换
     */
    public static String replace(String str, String searchStr, String replacement) {
        if (str == null || searchStr == null || replacement == null) {
            return str;
        }
        return str.replace(searchStr, replacement);
    }

    /**
     * 字符串替换（忽略大小写）
     */
    public static String replaceIgnoreCase(String str, String searchStr, String replacement) {
        if (str == null || searchStr == null || replacement == null) {
            return str;
        }
        return str.replaceAll("(?i)" + Pattern.quote(searchStr), replacement);
    }

    /**
     * 字符串是否包含指定字符
     */
    public static boolean contains(String str, String searchStr) {
        if (str == null || searchStr == null) {
            return false;
        }
        return str.contains(searchStr);
    }

    /**
     * 字符串是否包含指定字符（忽略大小写）
     */
    public static boolean containsIgnoreCase(String str, String searchStr) {
        if (str == null || searchStr == null) {
            return false;
        }
        return str.toLowerCase().contains(searchStr.toLowerCase());
    }

    /**
     * 字符串是否以指定字符开头
     */
    public static boolean startsWith(String str, String prefix) {
        if (str == null || prefix == null) {
            return false;
        }
        return str.startsWith(prefix);
    }

    /**
     * 字符串是否以指定字符结尾
     */
    public static boolean endsWith(String str, String suffix) {
        if (str == null || suffix == null) {
            return false;
        }
        return str.endsWith(suffix);
    }

    /**
     * 字符串是否只包含数字
     */
    public static boolean isNumeric(String str) {
        if (isEmpty(str)) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 字符串是否只包含字母
     */
    public static boolean isAlpha(String str) {
        if (isEmpty(str)) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if (!Character.isLetter(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 字符串是否只包含字母和数字
     */
    public static boolean isAlphanumeric(String str) {
        if (isEmpty(str)) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 字符串是否只包含空白字符
     */
    public static boolean isWhitespace(String str) {
        if (str == null) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if (!Character.isWhitespace(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 统计字符串中指定字符的出现次数
     */
    public static int countMatches(String str, String searchStr) {
        if (isEmpty(str) || isEmpty(searchStr)) {
            return 0;
        }
        int count = 0;
        int index = 0;
        while ((index = str.indexOf(searchStr, index)) != -1) {
            count++;
            index += searchStr.length();
        }
        return count;
    }

    /**
     * 删除字符串中的空白字符
     */
    public static String deleteWhitespace(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder result = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (!Character.isWhitespace(c)) {
                result.append(c);
            }
        }
        return result.toString();
    }

    /**
     * 字符串脱敏处理
     */
    public static String mask(String str, int start, int end, char maskChar) {
        if (isEmpty(str)) {
            return str;
        }
        if (start < 0) start = 0;
        if (end > str.length()) end = str.length();
        if (start >= end) {
            return str;
        }
        StringBuilder result = new StringBuilder(str);
        for (int i = start; i < end; i++) {
            result.setCharAt(i, maskChar);
        }
        return result.toString();
    }

    /**
     * 手机号脱敏
     */
    public static String maskPhone(String phone) {
        if (isEmpty(phone) || phone.length() < 7) {
            return phone;
        }
        return mask(phone, 3, phone.length() - 4, '*');
    }

    /**
     * 邮箱脱敏
     */
    public static String maskEmail(String email) {
        if (isEmpty(email) || !email.contains("@")) {
            return email;
        }
        int atIndex = email.indexOf('@');
        String localPart = email.substring(0, atIndex);
        String domain = email.substring(atIndex);
        
        if (localPart.length() <= 2) {
            return email;
        }
        
        String maskedLocal = mask(localPart, 1, localPart.length() - 1, '*');
        return maskedLocal + domain;
    }

    /**
     * 身份证号脱敏
     */
    public static String maskIdCard(String idCard) {
        if (isEmpty(idCard) || idCard.length() < 6) {
            return idCard;
        }
        return mask(idCard, 6, idCard.length() - 4, '*');
    }

    /**
     * 银行卡号脱敏
     */
    public static String maskBankCard(String bankCard) {
        if (isEmpty(bankCard) || bankCard.length() < 8) {
            return bankCard;
        }
        return mask(bankCard, 4, bankCard.length() - 4, '*');
    }

    /**
     * 生成随机字符串
     */
    public static String randomString(int length) {
        if (length <= 0) {
            return "";
        }
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder result = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            result.append(chars.charAt(random.nextInt(chars.length())));
        }
        return result.toString();
    }

    /**
     * 生成随机数字字符串
     */
    public static String randomNumeric(int length) {
        if (length <= 0) {
            return "";
        }
        StringBuilder result = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            result.append(random.nextInt(10));
        }
        return result.toString();
    }

    /**
     * 字符串转字节数组
     */
    public static byte[] toBytes(String str) {
        return str == null ? null : str.getBytes();
    }

    /**
     * 字节数组转字符串
     */
    public static String fromBytes(byte[] bytes) {
        return bytes == null ? null : new String(bytes);
    }

    /**
     * 字符串转十六进制
     */
    public static String toHex(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder hex = new StringBuilder();
        for (byte b : str.getBytes()) {
            hex.append(String.format("%02x", b));
        }
        return hex.toString();
    }

    /**
     * 十六进制转字符串
     */
    public static String fromHex(String hex) {
        if (isEmpty(hex)) {
            return null;
        }
        try {
            byte[] bytes = new byte[hex.length() / 2];
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) Integer.parseInt(hex.substring(2 * i, 2 * i + 2), 16);
            }
            return new String(bytes);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * 将double转换为保留两位小数的字符串
     * 四舍五入
     */
    public static String formatDouble(double value) {
        return String.format("%.2f", value);
    }

    /**
     * 将double转换为保留两位小数的字符串
     * 不进行四舍五入，直接截断
     */
    public static String formatDoubleTruncate(double value) {
        String str = String.valueOf(value);
        int dotIndex = str.indexOf(".");
        if (dotIndex == -1) {
            return str + ".00";
        }
        if (dotIndex == str.length() - 1) {
            return str + "00";
        }
        if (dotIndex == str.length() - 2) {
            return str + "0";
        }
        return str.substring(0, dotIndex + 3);
    }

    /**
     * 将BigDecimal转换为保留两位小数的字符串
     * 四舍五入
     */
    public static String formatBigDecimal(BigDecimal value) {
        if (value == null) {
            return null;
        }
        return value.setScale(2, RoundingMode.HALF_UP).toString();
    }

    /**
     * 将BigDecimal转换为保留两位小数的字符串
     * 不进行四舍五入，直接截断
     */
    public static String formatBigDecimalTruncate(BigDecimal value) {
        if (value == null) {
            return null;
        }
        return value.setScale(2, RoundingMode.DOWN).toString();
    }

    /**
     * 将字符串转换为BigDecimal
     * 如果转换失败返回null
     */
    public static BigDecimal toBigDecimal(String str) {
        if (isEmpty(str)) {
            return null;
        }
        try {
            return new BigDecimal(str);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * 将字符串转换为BigDecimal
     * 如果转换失败返回defaultValue
     */
    public static BigDecimal toBigDecimal(String str, BigDecimal defaultValue) {
        BigDecimal result = toBigDecimal(str);
        return result != null ? result : defaultValue;
    }

    /**
     * 格式化金额，将数字转换为保留两位小数的金额字符串
     * 例如：1234.5 -> 1,234.50
     */
    public static String formatMoney(BigDecimal amount) {
        if (amount == null) {
            return null;
        }
        DecimalFormat formatter = new DecimalFormat("#,##0.00");
        return formatter.format(amount);
    }
    public static String formatMoneyYuan(BigDecimal amount) {
        if (amount == null) {
            return null;
        }
        amount = formatMoneyYuan(amount, 6);
        return formatMoneyDown(amount);
    }
    public static String formatMoneyDown(BigDecimal amount) {
        if (amount == null) {
            return null;
        }
        DecimalFormat formatter = new DecimalFormat("#,##0.00");
        formatter.setRoundingMode(RoundingMode.DOWN);
        return formatter.format(amount);
    }

    /**
     * 格式化金额，将数字转换为保留两位小数的金额字符串
     * 例如：1234.5 -> 1,234.50
     */
    public static String formatMoney(double amount) {
        DecimalFormat formatter = new DecimalFormat("#,##0.00");
        return formatter.format(amount);
    }
    public static String formatMoneyYuan(double amount) {
        amount = amount / 100;
        return formatMoneyDown(amount);
    }
    public static String formatMoneyDown(double amount) {
        DecimalFormat formatter = new DecimalFormat("#,##0.00");
        formatter.setRoundingMode(RoundingMode.DOWN);
        return formatter.format(amount);
    }

    public static BigDecimal formatMoneyYuan(BigDecimal amount, int scale) {
        if (amount == null) {
            return null;
        }
        return amount.divide(HUNDRED, scale, RoundingMode.HALF_UP);
    }

    public static String checkBalance(BigDecimal balance) {
        if (balance == null) {
            return "金额不能为空";
        }
        if(balance.compareTo(BigDecimal.ZERO) <= 0) {
            return "金额必须大于0";
        }
        if(balance.scale() > 2) {
            return "金额格式错误";
        }
        return "";
    }

    public static Boolean checkInvalidId(Long id) {
        return id == null || id <= 0L;
    }
    public static Boolean checkInvalidId(Integer id) {
        return id == null || id <= 0L;
    }

    public static Boolean checkValidId(Long id) {
        return id != null && id > 0L;
    }

    /**
     * 安全提取BigDecimal值 - 处理盛付通返回的Number(9,2)类型
     */
    public static BigDecimal extractBigDecimal(Object value) {
        if (value == null) {
            return BigDecimal.ZERO;
        }

        try {
            // 如果已经是BigDecimal类型，直接返回
            if (value instanceof BigDecimal) {
                return (BigDecimal) value;
            }

            // 如果是Number类型（包括Double、Float、Integer等）
            if (value instanceof Number) {
                return BigDecimal.valueOf(((Number) value).doubleValue());
            }

            // 字符串类型转换
            String strValue = value.toString().trim();
            if (strValue.isEmpty()) {
                return BigDecimal.ZERO;
            }

            return new BigDecimal(strValue);

        } catch (Exception e) {
            log.warn("转换BigDecimal失败: value={}, type={}, error={}",
                    value, value.getClass().getSimpleName(), e.getMessage());
            return BigDecimal.ZERO;
        }
    }

    public static String numberToChinese(Integer value) {
        if(value == null)
            return "";
        switch (value) {
            case 1:
                return "一";
            case 2:
                return "二";
            case 3:
                return "三";
            case 4:
                return "四";
            case 5:
                return "五";
            case 6:
                return "六";
            case 7:
                return "日";
            default:
                return "";
        }
    }

    public static Integer weekToNumber(String value) {
        switch (value) {
            case "周一":
                return 1;
            case "周二":
                return 2;
            case "周三":
                return 3;
            case "周四":
                return 4;
            case "周五":
                return 5;
            case "周六":
                return 6;
            case "周日":
                return 7;
            default:
                return 0;
        }
    }

    public static String arrayToString(String[] imageArr, String s) {
        if (imageArr == null || imageArr.length == 0) {
            return "";
        }
        return String.join(s, imageArr);
    }

} 