package com.lab.keeper.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class StockInDTO {

    @NotNull(message = "耗材ID不能为空")
    private Long consumableId;

    @NotNull(message = "入库数量不能为空")
    @Min(value = 1, message = "入库数量至少为1")
    private Integer quantity;

    private BigDecimal price;
    private String supplier;

    @NotNull(message = "入库日期不能为空")
    private LocalDate inDate;

    private LocalDate expireDate;
    private String batchNo;
    private String remark;
}
