package com.lab.keeper.vo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class StockOutVO {

    private Long id;
    private String outNo;
    private Long consumableId;
    private String consumableName;
    private String consumableCode;
    private String specification;
    private String unit;
    private Integer quantity;
    private LocalDate outDate;
    private String usePurpose;
    private String department;
    private String receiver;
    private Long operatorId;
    private String operatorName;
    private String remark;
    private LocalDateTime createTime;
}
