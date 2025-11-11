package com.shopping.cart.model;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor 
@AllArgsConstructor
public class Cart {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)	
	private Long   id;	
	
	@OneToMany(fetch = FetchType.EAGER)
    private Set<Item> items;
}
