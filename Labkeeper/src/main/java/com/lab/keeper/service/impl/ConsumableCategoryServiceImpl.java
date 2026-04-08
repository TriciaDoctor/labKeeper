package com.lab.keeper.service.impl;

import com.lab.keeper.common.exception.BusinessException;
import com.lab.keeper.dto.CategoryDTO;
import com.lab.keeper.entity.ConsumableCategory;
import com.lab.keeper.mapper.ConsumableCategoryMapper;
import com.lab.keeper.mapper.ConsumableMapper;
import com.lab.keeper.service.ConsumableCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsumableCategoryServiceImpl implements ConsumableCategoryService {

    private final ConsumableCategoryMapper categoryMapper;
    private final ConsumableMapper consumableMapper;

    @Override
    public List<ConsumableCategory> listAll() {
        return categoryMapper.selectAll();
    }

    @Override
    public ConsumableCategory getById(Long id) {
        ConsumableCategory category = categoryMapper.selectById(id);
        if (category == null) {
            throw new BusinessException(404, "分类不存在");
        }
        return category;
    }

    @Override
    public void addCategory(CategoryDTO dto) {
        ConsumableCategory category = new ConsumableCategory();
        category.setName(dto.getName());
        category.setCode(dto.getCode());
        category.setParentId(dto.getParentId() != null ? dto.getParentId() : 0L);
        category.setSort(dto.getSort() != null ? dto.getSort() : 0);
        category.setRemark(dto.getRemark());
        categoryMapper.insert(category);
    }

    @Override
    public void updateCategory(CategoryDTO dto) {
        if (categoryMapper.selectById(dto.getId()) == null) {
            throw new BusinessException(404, "分类不存在");
        }
        ConsumableCategory category = new ConsumableCategory();
        category.setId(dto.getId());
        category.setName(dto.getName());
        category.setCode(dto.getCode());
        category.setParentId(dto.getParentId());
        category.setSort(dto.getSort());
        category.setRemark(dto.getRemark());
        categoryMapper.update(category);
    }

    @Override
    public void deleteCategory(Long id) {
        if (categoryMapper.selectById(id) == null) {
            throw new BusinessException(404, "分类不存在");
        }
        if (categoryMapper.countByParentId(id) > 0) {
            throw new BusinessException("该分类存在子分类，无法删除");
        }
        if (consumableMapper.countByCategoryId(id) > 0) {
            throw new BusinessException("该分类下存在耗材，无法删除");
        }
        categoryMapper.deleteById(id);
    }
}
