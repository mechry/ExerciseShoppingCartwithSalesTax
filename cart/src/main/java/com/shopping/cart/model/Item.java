package com.shopping.cart.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor 
@AllArgsConstructor
public class Item {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long     id;
	private String   name;
	private double   price;
    private int      quantity;
    @OneToOne
    @JoinColumn(name = "category_id", referencedColumnName = "id") 
    private Category category;
}
