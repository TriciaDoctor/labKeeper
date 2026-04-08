package com.lab.keeper.service;

import com.lab.keeper.dto.StockOutDTO;
import com.lab.keeper.common.result.PageResult;
import com.lab.keeper.vo.StockOutVO;

import java.time.LocalDate;

public interface StockOutService {

    PageResult<StockOutVO> listStockOut(Long consumableId, LocalDate startDate, LocalDate endDate,
                                       String department, String receiver, int page, int size);

    StockOutVO getById(Long id);

    void addStockOut(StockOutDTO dto, Long operatorId);

    void deleteStockOut(Long id, Long operatorId);
}
