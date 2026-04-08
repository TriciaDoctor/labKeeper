package com.lab.keeper.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class StockInVO {

    private Long id;
    private String inNo;
    private Long consumableId;
    private String consumableName;
    private String consumableCode;
    private String specification;
    private String unit;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal totalAmount;
    private String supplier;
    private LocalDate inDate;
    private LocalDate expireDate;
    private String batchNo;
    private Long operatorId;
    private String operatorName;
    private String remark;
    private LocalDateTime createTime;
}
