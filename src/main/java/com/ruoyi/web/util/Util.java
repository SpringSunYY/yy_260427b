package com.ruoyi.web.util;

import com.ruoyi.common.utils.StringUtils;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

@Component
/* loaded from: Util.class */
public class Util {
    public static String nameTest(String name) {
        if (StringUtils.isEmpty(name)) {
            return "姓名不能为空";
        }
        if (name.length() > 85) {
            return "姓名长度超出界限";
        }
        return "姓名检验合格";
    }

    public static String phoneTest(String phone) {
        if (StringUtils.isEmpty(phone)) {
            return "手机号码不能为空";
        }
        if (phone.length() != 11) {
            return "手机号码应为11位数";
        }
        if (Pattern.matches("^[1]([3-9])[0-9]{9}$", phone)) {
            return "手机号码检验合格";
        }
        return "请输入有效的手机号码";
    }

    public static String identityTest(String identity) {
        if (identity.length() == 18) {
            if (Pattern.matches("^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$", identity)) {
                return "身份证号码符合规范";
            }
            return "身份证号码不符合规范";
        } else if (identity.length() != 15 || !Pattern.matches("^[1-9]\\d{5}\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}$", identity)) {
            return "身份证号码不符合规范";
        } else {
            return "身份证号码符合规范";
        }
    }

    public static String passwordTest(String str) {
        if (StringUtils.isEmpty(str)) {
            return "不能为空";
        }
        if (8 > str.length() || str.length() > 20) {
            return "长度不符合规范";
        }
        return "长度符合规范";
    }

    public static String dateTest(String date) {
        if (StringUtils.isEmpty(date)) {
            return "时间不能为空";
        }
        if (date.length() > 85) {
            return "时间长度超出界限";
        }
        if (Pattern.matches("^(18|19|20)\\d{2}(-)((0[1-9])|(1[0-2]))(-)(([0-2][1-9])|10|20|30|31)$", date)) {
            return "时间符合规范";
        }
        return "时间不符合规范";
    }

    public static String stringTest(String str) {
        if (StringUtils.isEmpty(str)) {
            return "不能为空";
        }
        if (str.length() > 85) {
            return "长度不符合规范";
        }
        return "长度符合规范";
    }

    public static int fuzzyQuery(String str1, String str2) {
        return str1.indexOf(str2);
    }
}
