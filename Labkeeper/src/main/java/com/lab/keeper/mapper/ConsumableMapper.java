package com.lab.keeper.mapper;

import com.lab.keeper.entity.Consumable;
import com.lab.keeper.vo.ConsumableVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ConsumableMapper {

    Consumable selectById(@Param("id") Long id);

    Consumable selectByCode(@Param("code") String code);

    List<ConsumableVO> selectList(@Param("name") String name,
                                  @Param("code") String code,
                                  @Param("categoryId") Long categoryId,
                                  @Param("stockWarning") Boolean stockWarning);

    int insert(Consumable consumable);

    int update(Consumable consumable);

    int deleteById(@Param("id") Long id);

    int updateStock(@Param("id") Long id, @Param("quantity") Integer quantity);

    int countByCategoryId(@Param("categoryId") Long categoryId);
}
