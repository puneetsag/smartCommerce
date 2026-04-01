package com.smartcommerce.smartcommerce_api.service;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.smartcommerce.smartcommerce_api.dto.CategoryRequest;
import com.smartcommerce.smartcommerce_api.dto.CategoryResponse;

@Service
public interface CategoryService {

	// ✅ Create
	public CategoryResponse create(CategoryRequest request);

    // ✅ Get All (Pagination + Sorting 🔥)
	public Page<CategoryResponse> getAll(int page, int size, String sortBy, String direction);

    // ✅ Get By Id
	public CategoryResponse getById(Long id);

    // ✅ Update
	public CategoryResponse update(Long id, CategoryRequest request);

    // ✅ Delete
	public void delete(Long id);
}
