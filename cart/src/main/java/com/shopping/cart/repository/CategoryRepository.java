package com.shopping.cart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shopping.cart.model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>{
}

