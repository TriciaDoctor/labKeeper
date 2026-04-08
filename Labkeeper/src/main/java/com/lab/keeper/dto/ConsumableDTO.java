package com.lab.keeper.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ConsumableDTO {

    private Long id;

    @NotBlank(message = "耗材编码不能为空")
    private String code;

    @NotBlank(message = "耗材名称不能为空")
    private String name;

    @NotNull(message = "耗材分类不能为空")
    private Long categoryId;

    private String specification;
    private String unit;
    private String brand;
    private String supplier;
    private Integer minStock;
    private BigDecimal price;
    private String storageLocation;
    private String remark;
}
