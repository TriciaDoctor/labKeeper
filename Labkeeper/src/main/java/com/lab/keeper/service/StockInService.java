package com.lab.keeper.service;

import com.lab.keeper.dto.StockInDTO;
import com.lab.keeper.common.result.PageResult;
import com.lab.keeper.vo.StockInVO;

import java.time.LocalDate;

public interface StockInService {

    PageResult<StockInVO> listStockIn(Long consumableId, LocalDate startDate, LocalDate endDate,
                                     String supplier, int page, int size);

    StockInVO getById(Long id);

    void addStockIn(StockInDTO dto, Long operatorId);

    void deleteStockIn(Long id, Long operatorId);
}
