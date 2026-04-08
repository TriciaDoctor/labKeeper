package com.lab.keeper.controller;

import com.lab.keeper.common.result.PageResult;
import com.lab.keeper.common.result.Result;
import com.lab.keeper.dto.ConsumableDTO;
import com.lab.keeper.service.ConsumableService;
import com.lab.keeper.vo.ConsumableVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consumables")
@RequiredArgsConstructor
public class ConsumableController {

    private final ConsumableService consumableService;

    @GetMapping
    public Result<PageResult<ConsumableVO>> list(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String code,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Boolean stockWarning,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return Result.success(consumableService.listConsumables(name, code, categoryId, stockWarning, page, size));
    }

    @GetMapping("/{id}")
    public Result<ConsumableVO> getById(@PathVariable Long id) {
        return Result.success(consumableService.getById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> add(@Valid @RequestBody ConsumableDTO dto) {
        consumableService.addConsumable(dto);
        return Result.success();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> update(@PathVariable Long id, @Valid @RequestBody ConsumableDTO dto) {
        dto.setId(id);
        consumableService.updateConsumable(dto);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> delete(@PathVariable Long id) {
        consumableService.deleteConsumable(id);
        return Result.success();
    }
}
