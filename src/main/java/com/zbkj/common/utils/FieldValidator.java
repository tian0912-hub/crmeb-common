package com.zbkj.common.utils;

import lombok.Data;

@Data
public class FieldValidator {
    private final String value;
    private String errorMessage;
    private Integer minLength;
    private Integer maxLength;
    private Boolean isPhone;
    private Boolean isTelPhone;
    private Boolean isEmail;
    private Boolean isDigits;
    private Boolean isNumber;

    public FieldValidator(String value, String errorMessage) {
        this.value = value;
        this.errorMessage = errorMessage;
    }

    // 可链式设置最小长度
    public FieldValidator minLength(int minLength) {
        this.minLength = minLength;
        return this;
    }

    // 可链式设置最大长度
    public FieldValidator maxLength(int maxLength) {
        this.maxLength = maxLength;
        return this;
    }

    // 可链式设置手机号码
    public FieldValidator isPhone(boolean isPhone) {
        this.isPhone = isPhone;
        return this;
    }
    // 可链式设置手机号码和座机号码
    public FieldValidator isTelPhone(boolean isTelPhone) {
        this.isTelPhone = isTelPhone;
        return this;
    }
    // 可链式设置校验邮箱
    public FieldValidator isEmail(boolean isEmail) {
        this.isEmail = isEmail;
        return this;
    }
    // 可链式设置正整数
    public FieldValidator isDigits(boolean isDigits) {
        this.isDigits = isDigits;
        return this;
    }
    // 可链式设置合法数值
    public FieldValidator isNumber(boolean isNumber) {
        this.isNumber = isNumber;
        return this;
    }

    public boolean isValid() {
        if (value == null || value.trim().isEmpty()) {
            return false; // 原来的非空校验
        }
        if (minLength != null && value.length() < minLength) {
            errorMessage = "长度不能小于" + minLength;
            return false;
        }
        if (maxLength != null && value.length() > maxLength) {
            errorMessage = "长度不能大于" + maxLength;
            return false;
        }
        if(isPhone != null && isPhone && !ValidationUtils.isMobilePhone(value)) {
            errorMessage = "手机号码格式错误";
            return false;
        }
        if(isTelPhone != null && isTelPhone && !ValidationUtils.isTelephone(value)) {
            errorMessage = "电话号码格式错误";
            return false;
        }
        if(isEmail != null && isEmail && !ValidationUtils.isEmail(value)) {
            errorMessage = "邮箱格式错误";
            return false;
        }
        if(isDigits != null && isDigits && !ValidationUtils.isDigits(value)) {
            errorMessage = "请输入正整数";
            return false;
        }
        if(isNumber != null && isNumber && !ValidationUtils.isNumber(value)) {
            errorMessage = "请输入合法数值";
            return false;
        }
        return true;
    }
}

