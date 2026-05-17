package com.ruoyi.web.pojo.DTO;

import com.baomidou.mybatisplus.annotation.TableField;
import com.ruoyi.web.pojo.PerfectThinkingSummary;
import com.ruoyi.web.pojo.VO.FileUploadVo;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/* loaded from: PerfectThinkingSummaryDTO.class */
@EqualsAndHashCode(callSuper = true)
@Data
public class PerfectThinkingSummaryDTO extends PerfectThinkingSummary {
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
}
