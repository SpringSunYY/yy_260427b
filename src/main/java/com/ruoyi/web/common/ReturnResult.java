package com.ruoyi.web.common;

import com.baomidou.mybatisplus.extension.api.R;

/* loaded from: ReturnResult.class */
public class ReturnResult {
    public static R result(boolean result) {
        if (result) {
            return R.ok("操作成功");
        }
        return R.failed("操作失败");
    }
}
