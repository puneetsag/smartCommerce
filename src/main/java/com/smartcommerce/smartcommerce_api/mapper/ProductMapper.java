package com.smartcommerce.smartcommerce_api.mapper;

import com.smartcommerce.smartcommerce_api.dto.ProductResponse;
import com.smartcommerce.smartcommerce_api.entity.Product;

public class ProductMapper {

	public ProductResponse mapToResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .categoryId(product.getCategory().getId())
                .categoryName(product.getCategory().getName())
                .build();
    }
}
