package com.ruoyi.web.pojo;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;

/* loaded from: PropertyManagementDto.class */
@EqualsAndHashCode(callSuper = true)
@Data
public class PropertyManagementDto extends PerfectPropertyManagement {
    private List<PerfectShareholderRatio> shareholderRatio = new ArrayList<>();

}
