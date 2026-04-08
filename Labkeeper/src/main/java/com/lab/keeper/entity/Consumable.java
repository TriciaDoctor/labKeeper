package com.lab.keeper.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Consumable {

    private Long id;
    private String code;
    private String name;
    private Long categoryId;
    private String specification;
    private String unit;
    private String brand;
    private String supplier;
    private Integer minStock;
    private Integer currentStock;
    private BigDecimal price;
    private String storageLocation;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;
}
