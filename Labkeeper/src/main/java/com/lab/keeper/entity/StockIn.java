package com.lab.keeper.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class StockIn {

    private Long id;
    private String inNo;
    private Long consumableId;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal totalAmount;
    private String supplier;
    private LocalDate inDate;
    private LocalDate expireDate;
    private String batchNo;
    private Long operatorId;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;
}
