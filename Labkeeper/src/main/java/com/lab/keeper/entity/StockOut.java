package com.lab.keeper.entity;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class StockOut {

    private Long id;
    private String outNo;
    private Long consumableId;
    private Integer quantity;
    private LocalDate outDate;
    private String usePurpose;
    private String department;
    private String receiver;
    private Long operatorId;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;
}
