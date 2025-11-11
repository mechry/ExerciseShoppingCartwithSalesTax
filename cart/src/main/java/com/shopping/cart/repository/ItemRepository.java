package com.shopping.cart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shopping.cart.model.Category;
import com.shopping.cart.model.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long>{

}
