package com.lab.keeper.controller;

import com.lab.keeper.common.result.PageResult;
import com.lab.keeper.common.result.Result;
import com.lab.keeper.dto.StockOutDTO;
import com.lab.keeper.service.StockOutService;
import com.lab.keeper.vo.StockOutVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/stock-out")
@RequiredArgsConstructor
public class StockOutController {

    private final StockOutService stockOutService;

    @GetMapping
    public Result<PageResult<StockOutVO>> list(
            @RequestParam(required = false) Long consumableId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String receiver,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return Result.success(stockOutService.listStockOut(consumableId, startDate, endDate, department, receiver, page, size));
    }

    @GetMapping("/{id}")
    public Result<StockOutVO> getById(@PathVariable Long id) {
        return Result.success(stockOutService.getById(id));
    }

    @PostMapping
    public Result<Void> add(@Valid @RequestBody StockOutDTO dto, Authentication auth) {
        Long operatorId = (Long) auth.getCredentials();
        stockOutService.addStockOut(dto, operatorId);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id, Authentication auth) {
        Long operatorId = (Long) auth.getCredentials();
        stockOutService.deleteStockOut(id, operatorId);
        return Result.success();
    }
}
