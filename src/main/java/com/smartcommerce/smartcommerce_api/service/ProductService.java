package com.smartcommerce.smartcommerce_api.service;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.smartcommerce.smartcommerce_api.dto.ProductRequest;
import com.smartcommerce.smartcommerce_api.dto.ProductResponse;

@Service
public interface ProductService {

	// ✅ Create Product
    public ProductResponse create(ProductRequest request);

    // ✅ Get All (with optional category filter 🔥)
    public Page<ProductResponse> getAll(int page, int size, String sortBy, String direction, Long categoryId);

    // ✅ Get By Id
    public ProductResponse getById(Long id);

    // ✅ Update
    public ProductResponse update(Long id, ProductRequest request);

    // ✅ Delete
    public void delete(Long id);
}
