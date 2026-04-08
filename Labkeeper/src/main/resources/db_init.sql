-- 创建数据库
CREATE DATABASE IF NOT EXISTS lab_keeper CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE lab_keeper;

-- 用户表
CREATE TABLE IF NOT EXISTS `sys_user` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username`    VARCHAR(50)  NOT NULL COMMENT '用户名',
    `password`    VARCHAR(255) NOT NULL COMMENT '密码（加密）',
    `real_name`   VARCHAR(50)  COMMENT '真实姓名',
    `email`       VARCHAR(100) COMMENT '邮箱',
    `phone`       VARCHAR(20)  COMMENT '手机号',
    `role`        VARCHAR(20)  NOT NULL DEFAULT 'USER' COMMENT '角色：ADMIN/USER',
    `status`      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：0禁用 1启用',
    `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`     TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除：0未删除 1已删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- 耗材分类表
CREATE TABLE IF NOT EXISTS `consumable_category` (
    `id`          BIGINT      NOT NULL AUTO_INCREMENT COMMENT '分类ID',
    `name`        VARCHAR(50) NOT NULL COMMENT '分类名称',
    `code`        VARCHAR(30) COMMENT '分类编码',
    `parent_id`   BIGINT      DEFAULT 0 COMMENT '父分类ID，0为顶级',
    `sort`        INT         DEFAULT 0 COMMENT '排序号',
    `remark`      VARCHAR(255) COMMENT '备注',
    `create_time` DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted`     TINYINT     NOT NULL DEFAULT 0,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='耗材分类表';

-- 耗材信息表
CREATE TABLE IF NOT EXISTS `consumable` (
    `id`              BIGINT          NOT NULL AUTO_INCREMENT COMMENT '耗材ID',
    `code`            VARCHAR(50)     NOT NULL COMMENT '耗材编码',
    `name`            VARCHAR(100)    NOT NULL COMMENT '耗材名称',
    `category_id`     BIGINT          NOT NULL COMMENT '分类ID',
    `specification`   VARCHAR(100)    COMMENT '规格型号',
    `unit`            VARCHAR(20)     COMMENT '单位',
    `brand`           VARCHAR(50)     COMMENT '品牌',
    `supplier`        VARCHAR(100)    COMMENT '供应商',
    `min_stock`       INT             DEFAULT 0 COMMENT '最低库存预警值',
    `current_stock`   INT             NOT NULL DEFAULT 0 COMMENT '当前库存',
    `price`           DECIMAL(10, 2)  COMMENT '单价',
    `storage_location` VARCHAR(100)   COMMENT '存放位置',
    `remark`          VARCHAR(500)    COMMENT '备注',
    `create_time`     DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time`     DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted`         TINYINT         NOT NULL DEFAULT 0,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='耗材信息表';

-- 入库记录表
CREATE TABLE IF NOT EXISTS `stock_in` (
    `id`             BIGINT         NOT NULL AUTO_INCREMENT COMMENT '入库ID',
    `in_no`          VARCHAR(30)    NOT NULL COMMENT '入库单号',
    `consumable_id`  BIGINT         NOT NULL COMMENT '耗材ID',
    `quantity`       INT            NOT NULL COMMENT '入库数量',
    `price`          DECIMAL(10, 2) COMMENT '入库单价',
    `total_amount`   DECIMAL(12, 2) COMMENT '入库总金额',
    `supplier`       VARCHAR(100)   COMMENT '供应商',
    `in_date`        DATE           NOT NULL COMMENT '入库日期',
    `expire_date`    DATE           COMMENT '有效期',
    `batch_no`       VARCHAR(50)    COMMENT '批次号',
    `operator_id`    BIGINT         NOT NULL COMMENT '操作人ID',
    `remark`         VARCHAR(500)   COMMENT '备注',
    `create_time`    DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time`    DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted`        TINYINT        NOT NULL DEFAULT 0,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_in_no` (`in_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='耗材入库记录表';

-- 出库记录表
CREATE TABLE IF NOT EXISTS `stock_out` (
    `id`             BIGINT         NOT NULL AUTO_INCREMENT COMMENT '出库ID',
    `out_no`         VARCHAR(30)    NOT NULL COMMENT '出库单号',
    `consumable_id`  BIGINT         NOT NULL COMMENT '耗材ID',
    `quantity`       INT            NOT NULL COMMENT '出库数量',
    `out_date`       DATE           NOT NULL COMMENT '出库日期',
    `use_purpose`    VARCHAR(200)   COMMENT '用途',
    `department`     VARCHAR(50)    COMMENT '领用部门',
    `receiver`       VARCHAR(50)    COMMENT '领用人',
    `operator_id`    BIGINT         NOT NULL COMMENT '操作人ID',
    `remark`         VARCHAR(500)   COMMENT '备注',
    `create_time`    DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time`    DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted`        TINYINT        NOT NULL DEFAULT 0,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_out_no` (`out_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='耗材出库记录表';

-- 初始化管理员账号（密码：admin123）
INSERT INTO `sys_user` (`username`, `password`, `real_name`, `role`, `status`)
VALUES ('admin', '$2a$10$Nu/YV6AmkCcjfk4R4p8v0OpuA2G4jcUfwya1W.ZqmUB1spcdW2mqO', '管理员', 'ADMIN', 1);

-- 初始化耗材分类数据
INSERT INTO `consumable_category` (`name`, `code`, `parent_id`, `sort`) VALUES
('化学试剂', 'CHEM', 0, 1),
('玻璃器皿', 'GLASS', 0, 2),
('耗材耗品', 'CONSUM', 0, 3),
('防护用品', 'PROTECT', 0, 4),
('仪器配件', 'PARTS', 0, 5);
