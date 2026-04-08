package com.lab.keeper.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class StockOutDTO {

    @NotNull(message = "耗材ID不能为空")
    private Long consumableId;

    @NotNull(message = "出库数量不能为空")
    @Min(value = 1, message = "出库数量至少为1")
    private Integer quantity;

    @NotNull(message = "出库日期不能为空")
    private LocalDate outDate;

    private String usePurpose;

    @NotBlank(message = "领用部门不能为空")
    private String department;

    @NotBlank(message = "领用人不能为空")
    private String receiver;

    private String remark;
}
