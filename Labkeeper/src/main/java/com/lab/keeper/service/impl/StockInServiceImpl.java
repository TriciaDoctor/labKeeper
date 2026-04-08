package com.lab.keeper.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lab.keeper.common.exception.BusinessException;
import com.lab.keeper.common.result.PageResult;
import com.lab.keeper.dto.StockInDTO;
import com.lab.keeper.entity.Consumable;
import com.lab.keeper.entity.StockIn;
import com.lab.keeper.mapper.ConsumableMapper;
import com.lab.keeper.mapper.StockInMapper;
import com.lab.keeper.service.StockInService;
import com.lab.keeper.util.NoGenerator;
import com.lab.keeper.vo.StockInVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StockInServiceImpl implements StockInService {

    private final StockInMapper stockInMapper;
    private final ConsumableMapper consumableMapper;

    @Override
    public PageResult<StockInVO> listStockIn(Long consumableId, LocalDate startDate, LocalDate endDate,
                                             String supplier, int page, int size) {
        PageHelper.startPage(page, size);
        List<StockInVO> list = stockInMapper.selectList(consumableId, startDate, endDate, supplier);
        PageInfo<StockInVO> pageInfo = new PageInfo<>(list);
        return PageResult.of(pageInfo.getTotal(), list);
    }

    @Override
    public StockInVO getById(Long id) {
        StockInVO vo = stockInMapper.selectById(id);
        if (vo == null) {
            throw new BusinessException(404, "入库记录不存在");
        }
        return vo;
    }

    @Override
    @Transactional
    public void addStockIn(StockInDTO dto, Long operatorId) {
        Consumable consumable = consumableMapper.selectById(dto.getConsumableId());
        if (consumable == null) {
            throw new BusinessException(404, "耗材不存在");
        }

        StockIn stockIn = new StockIn();
        stockIn.setInNo(NoGenerator.generateInNo());
        stockIn.setConsumableId(dto.getConsumableId());
        stockIn.setQuantity(dto.getQuantity());
        stockIn.setPrice(dto.getPrice());
        if (dto.getPrice() != null) {
            stockIn.setTotalAmount(dto.getPrice().multiply(BigDecimal.valueOf(dto.getQuantity())));
        }
        stockIn.setSupplier(dto.getSupplier());
        stockIn.setInDate(dto.getInDate());
        stockIn.setExpireDate(dto.getExpireDate());
        stockIn.setBatchNo(dto.getBatchNo());
        stockIn.setOperatorId(operatorId);
        stockIn.setRemark(dto.getRemark());
        stockInMapper.insert(stockIn);

        // 更新库存
        consumableMapper.updateStock(dto.getConsumableId(), dto.getQuantity());
    }

    @Override
    @Transactional
    public void deleteStockIn(Long id, Long operatorId) {
        StockInVO vo = stockInMapper.selectById(id);
        if (vo == null) {
            throw new BusinessException(404, "入库记录不存在");
        }
        stockInMapper.deleteById(id);
        // 回滚库存
        consumableMapper.updateStock(vo.getConsumableId(), -vo.getQuantity());
    }
}
