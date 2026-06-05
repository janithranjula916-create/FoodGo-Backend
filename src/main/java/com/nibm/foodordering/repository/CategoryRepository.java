package com.nibm.foodordering.repository;

import com.nibm.foodordering.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}