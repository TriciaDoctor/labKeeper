package com.lab.keeper.mapper;

import com.lab.keeper.entity.StockIn;
import com.lab.keeper.vo.StockInVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface StockInMapper {

    StockInVO selectById(@Param("id") Long id);

    List<StockInVO> selectList(@Param("consumableId") Long consumableId,
                               @Param("startDate") LocalDate startDate,
                               @Param("endDate") LocalDate endDate,
                               @Param("supplier") String supplier);

    int insert(StockIn stockIn);

    int deleteById(@Param("id") Long id);
}
