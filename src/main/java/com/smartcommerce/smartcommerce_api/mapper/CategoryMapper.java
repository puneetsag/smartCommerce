package com.smartcommerce.smartcommerce_api.mapper;

import com.smartcommerce.smartcommerce_api.dto.CategoryResponse;
import com.smartcommerce.smartcommerce_api.entity.Category;

public class CategoryMapper {

	public CategoryResponse mapToResponse(Category category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }
}
