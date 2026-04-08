package com.lab.keeper.service;

import com.lab.keeper.dto.CategoryDTO;
import com.lab.keeper.entity.ConsumableCategory;

import java.util.List;

public interface ConsumableCategoryService {

    List<ConsumableCategory> listAll();

    ConsumableCategory getById(Long id);

    void addCategory(CategoryDTO dto);

    void updateCategory(CategoryDTO dto);

    void deleteCategory(Long id);
}
