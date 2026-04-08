package com.lab.keeper.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ConsumableVO {

    private Long id;
    private String code;
    private String name;
    private Long categoryId;
    private String categoryName;
    private String specification;
    private String unit;
    private String brand;
    private String supplier;
    private Integer minStock;
    private Integer currentStock;
    private BigDecimal price;
    private String storageLocation;
    private String remark;
    // 是否库存预警
    private Boolean stockWarning;
}
