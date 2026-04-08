package com.lab.keeper.service;

import com.lab.keeper.dto.ConsumableDTO;
import com.lab.keeper.common.result.PageResult;
import com.lab.keeper.vo.ConsumableVO;

public interface ConsumableService {

    PageResult<ConsumableVO> listConsumables(String name, String code, Long categoryId,
                                             Boolean stockWarning, int page, int size);

    ConsumableVO getById(Long id);

    void addConsumable(ConsumableDTO dto);

    void updateConsumable(ConsumableDTO dto);

    void deleteConsumable(Long id);
}
