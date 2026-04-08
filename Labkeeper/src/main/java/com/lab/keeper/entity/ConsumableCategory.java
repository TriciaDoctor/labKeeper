package com.lab.keeper.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ConsumableCategory {

    private Long id;
    private String name;
    private String code;
    private Long parentId;
    private Integer sort;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;
}
