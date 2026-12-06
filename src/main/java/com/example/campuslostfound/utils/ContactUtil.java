package com.example.campuslostfound.utils;

public class ContactUtil {

    public static String mask(String contact) {

        // 1. 如果联系方式为空，直接返回
        if (contact == null || contact.isBlank()) {
            return contact;
        }

        int length = contact.length();

        // 2. 长度不足或等于2，全部用星号代替
        if (length <= 2) {
            return "*".repeat(length);
        }

        // 3. 长度在3到6之间，保留首尾字符
        if (length <= 6) {
            return contact.charAt(0)
                    + "*".repeat(length - 2)
                    + contact.charAt(length - 1);
        }

        // 4. 长度大于6，保留前三位和后四位
        return contact.substring(0, 3)
                + "****"
                + contact.substring(length - 4);
    }
}