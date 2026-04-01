package com.smartcommerce.smartcommerce_api.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.smartcommerce.smartcommerce_api.dto.ProductRequest;
import com.smartcommerce.smartcommerce_api.dto.ProductResponse;
import com.smartcommerce.smartcommerce_api.entity.Category;
import com.smartcommerce.smartcommerce_api.entity.Product;
import com.smartcommerce.smartcommerce_api.exception.ResourceNotFoundException;
import com.smartcommerce.smartcommerce_api.mapper.ProductMapper;
import com.smartcommerce.smartcommerce_api.repository.CategoryRepository;
import com.smartcommerce.smartcommerce_api.repository.ProductRepository;
import com.smartcommerce.smartcommerce_api.service.ProductService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;
	private final CategoryRepository catRepository;
	private final ProductMapper productMapper;

	@Override
	public ProductResponse create(ProductRequest request) {

		log.info("Creating product: {}", request.getName());

		Category category = catRepository.findById(request.getCategoryId())
				.orElseThrow(() -> new ResourceNotFoundException("Category not found"));

		Product product = Product.builder()
				.name(request.getName())
				.description(request.getDescription())
				.price(request.getPrice())
				.quantity(request.getQuantity())
				.category(category)
				.build();

		return productMapper.mapToResponse(product);
	}

	@Override
	public Page<ProductResponse> getAll(int page, int size, String sortBy, String direction, Long categoryId) {

		Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Product> products;

        if (categoryId != null) {
            products = productRepository.findByCategoryId(categoryId, pageable);
        } else {
            products = productRepository.findAll(pageable);
        }

        return products.map(productMapper::mapToResponse);
	}

	@Override
	public ProductResponse getById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ProductResponse update(Long id, ProductRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		
	}

	
}
