package com.smartcommerce.smartcommerce_api.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.smartcommerce.smartcommerce_api.dto.CategoryRequest;
import com.smartcommerce.smartcommerce_api.dto.CategoryResponse;
import com.smartcommerce.smartcommerce_api.entity.Category;
import com.smartcommerce.smartcommerce_api.exception.BadRequestException;
import com.smartcommerce.smartcommerce_api.exception.ResourceNotFoundException;
import com.smartcommerce.smartcommerce_api.mapper.CategoryMapper;
import com.smartcommerce.smartcommerce_api.repository.CategoryRepository;
import com.smartcommerce.smartcommerce_api.service.CategoryService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository catRepository;
	private final CategoryMapper catMapper;	

	@Override
	public CategoryResponse create(CategoryRequest request) {

		log.info( "Creating Category : {}", request.getName() );

		if(catRepository.existsByName(request.getName())) 
			throw new BadRequestException("Category already exists...");

		Category category = Category.builder()
				.name(request.getName())
				.description(request.getDescription())
				.build();

		return catMapper.mapToResponse(category);
	}

	@Override
	public Page<CategoryResponse> getAll(int page, int size, String sortBy, String direction) {

		log.info("Fetching categories page: {}, size: {}", page, size);

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

		return catRepository.findAll(pageable)
				.map(category -> catMapper.mapToResponse(category));
	}

	@Override
	public CategoryResponse getById(Long id) {

		Category category = catRepository.findById(id)
				.orElseThrow( () -> new ResourceNotFoundException("Category does not exist by the id : " + id ));

		return catMapper.mapToResponse(category);
	}

	@Override
	public CategoryResponse update(Long id, CategoryRequest request) {

		Category category = catRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category does not exist by the id : " + id ));

		category.setName(request.getName());
		category.setDescription(request.getDescription());

		Category savedCategory = catRepository.save(category);
		
		return catMapper.mapToResponse(savedCategory);
	}

	@Override
	public void delete(Long id) {

		if( !catRepository.existsById(id) ) 
			throw new ResourceNotFoundException("Category does not exist by the id : " + id );

		catRepository.deleteById(id);
	}
}
