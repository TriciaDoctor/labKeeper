package com.lab.keeper.mapper;

import com.lab.keeper.entity.ConsumableCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ConsumableCategoryMapper {

    ConsumableCategory selectById(@Param("id") Long id);

    List<ConsumableCategory> selectAll();

    List<ConsumableCategory> selectByParentId(@Param("parentId") Long parentId);

    int insert(ConsumableCategory category);

    int update(ConsumableCategory category);

    int deleteById(@Param("id") Long id);

    int countByParentId(@Param("parentId") Long parentId);
}
