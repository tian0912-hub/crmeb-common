package com.zbkj.common.utils;

import cn.hutool.core.util.IdcardUtil;
import cn.hutool.core.util.StrUtil;

import java.util.regex.Pattern;

/**
 * 校验工具类
 * 提供各种字段格式校验的静态方法
 */
public class ValidationUtils {
    
    // 手机号码正则表达式
    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");
    
    // 电话号码正则表达式（支持手机号和固定电话）
    private static final Pattern TELEPHONE_PATTERN = Pattern.compile("^(0\\d{2,3}-?[1-9]\\d{6,7}|1[3-9]\\d{9})$");
    
    // 固定电话正则表达式
    private static final Pattern LANDLINE_PATTERN = Pattern.compile("^0\\d{2,3}-?[1-9]\\d{6,7}$");
    
    // 统一社会信用代码正则表达式
    private static final Pattern BUSINESS_LICENSE_PATTERN = Pattern.compile("^[0-9A-HJ-NPQRTUWXY]{2}\\d{6}[0-9A-HJ-NPQRTUWXY]{10}$");
    
    // 邮箱正则表达式
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    // 正整数正则表达式
    private static final Pattern DIGITS_PATTERN = Pattern.compile("^[1-9]\\d*$");

    // 合法数值正则表达式
    private static final Pattern NUMBER_PATTERN = Pattern.compile("^[+-]?\\d+(\\.\\d+)?$");

    /**
     * 校验手机号码
     * @param phone 手机号码
     * @return 是否有效
     */
    public static boolean isMobilePhone(String phone) {
        if (StrUtil.isBlank(phone)) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone.trim()).matches();
    }
    
    /**
     * 校验电话号码（支持手机号和固定电话）
     * @param telephone 电话号码
     * @return 是否有效
     */
    public static boolean isTelephone(String telephone) {
        if (StrUtil.isBlank(telephone)) {
            return false;
        }
        return TELEPHONE_PATTERN.matcher(telephone.trim()).matches();
    }
    
    /**
     * 校验固定电话号码
     * @param landline 固定电话号码
     * @return 是否有效
     */
    public static boolean isLandlinePhone(String landline) {
        if (StrUtil.isBlank(landline)) {
            return false;
        }
        return LANDLINE_PATTERN.matcher(landline.trim()).matches();
    }

    
    /**
     * 校验身份证号码
     * @param idCard 身份证号码
     * @return 是否有效
     */
    public static boolean isIdCard(String idCard) {
        if (StrUtil.isBlank(idCard)) {
            return false;
        }
        return IdcardUtil.isValidCard(idCard.trim());
    }
    
    /**
     * 校验营业执照号码（统一社会信用代码）
     * @param licenseCode 营业执照号码
     * @return 是否有效
     */
    public static boolean isBusinessLicense(String licenseCode) {
        if (StrUtil.isBlank(licenseCode)) {
            return false;
        }
        return BUSINESS_LICENSE_PATTERN.matcher(licenseCode.trim()).matches();
    }
    
    /**
     * 校验邮箱
     * @param email 邮箱地址
     * @return 是否有效
     */
    public static boolean isEmail(String email) {
        if (StrUtil.isBlank(email)) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * 校验正整数（不含 0）
     * @param value 待校验字符串
     * @return 是否有效
     */
    public static boolean isDigits(String value) {
        if (StrUtil.isBlank(value)) {
            return false;
        }
        return DIGITS_PATTERN.matcher(value.trim()).matches();
    }

    /**
     * 校验合法数值（整数或小数，可带正负号）
     * @param value 待校验字符串
     * @return 是否有效
     */
    public static boolean isNumber(String value) {
        if (StrUtil.isBlank(value)) {
            return false;
        }
        return NUMBER_PATTERN.matcher(value.trim()).matches();
    }
    
    /**
     * 校验银行卡号（简单校验，只校验长度和数字）
     * @param bankCardNo 银行卡号
     * @return 是否有效
     */
    public static boolean isBankCard(String bankCardNo) {
        if (StrUtil.isBlank(bankCardNo)) {
            return false;
        }
        String cardNo = bankCardNo.trim().replaceAll("\\s", "");
        return cardNo.matches("^\\d{16,19}$");
    }
    
    /**
     * 校验统一社会信用代码的校验位
     * @param creditCode 统一社会信用代码
     * @return 是否有效
     */
    public static boolean isCreditCode(String creditCode) {
        if (StrUtil.isBlank(creditCode) || creditCode.length() != 18) {
            return false;
        }
        
        // 统一社会信用代码字符集
        String[] codeArray = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y"};
        
        // 统一社会信用代码各位置上的加权因子
        int[] weights = {1, 3, 9, 27, 19, 26, 16, 17, 20, 29, 25, 13, 8, 24, 10, 30, 28};
        
        try {
            int sum = 0;
            for (int i = 0; i < 17; i++) {
                char c = creditCode.charAt(i);
                int index = -1;
                for (int j = 0; j < codeArray.length; j++) {
                    if (codeArray[j].equals(String.valueOf(c))) {
                        index = j;
                        break;
                    }
                }
                if (index == -1) {
                    return false;
                }
                sum += index * weights[i];
            }
            
            int checkCode = (31 - sum % 31) % 31;
            String expectedCheckChar = codeArray[checkCode];
            String actualCheckChar = String.valueOf(creditCode.charAt(17));
            
            return expectedCheckChar.equals(actualCheckChar);
        } catch (Exception e) {
            return false;
        }
    }
} 