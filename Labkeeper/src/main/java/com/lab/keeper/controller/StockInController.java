package com.lab.keeper.controller;

import com.lab.keeper.common.result.PageResult;
import com.lab.keeper.common.result.Result;
import com.lab.keeper.dto.StockInDTO;
import com.lab.keeper.service.StockInService;
import com.lab.keeper.vo.StockInVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/stock-in")
@RequiredArgsConstructor
public class StockInController {

    private final StockInService stockInService;

    @GetMapping
    public Result<PageResult<StockInVO>> list(
            @RequestParam(required = false) Long consumableId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) String supplier,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return Result.success(stockInService.listStockIn(consumableId, startDate, endDate, supplier, page, size));
    }

    @GetMapping("/{id}")
    public Result<StockInVO> getById(@PathVariable Long id) {
        return Result.success(stockInService.getById(id));
    }

    @PostMapping
    public Result<Void> add(@Valid @RequestBody StockInDTO dto, Authentication auth) {
        Long operatorId = (Long) auth.getCredentials();
        stockInService.addStockIn(dto, operatorId);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id, Authentication auth) {
        Long operatorId = (Long) auth.getCredentials();
        stockInService.deleteStockIn(id, operatorId);
        return Result.success();
    }
}
