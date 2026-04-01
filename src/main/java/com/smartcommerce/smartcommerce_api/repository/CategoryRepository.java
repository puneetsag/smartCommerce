package com.smartcommerce.smartcommerce_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcommerce.smartcommerce_api.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

	boolean existsByName( String name );
}
