package com.shopping.cart;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.shopping.cart.cartController.CartController;
import com.shopping.cart.model.Cart;
import com.shopping.cart.model.CartPriceDetails;
import com.shopping.cart.model.Category;
import com.shopping.cart.model.Item;
import com.shopping.cart.repository.CartRepository;
import com.shopping.cart.repository.CategoryRepository;
import com.shopping.cart.repository.ItemRepository;



@SpringBootApplication
public class CartApplication {

	public static void main(String[] args) {
		SpringApplication.run(CartApplication.class, args);
	}
	
	@Autowired
	private CartController cartController;

  
	@Bean
    CommandLineRunner dataLoader(CategoryRepository categoryRepository, ItemRepository itemRepository, CartRepository cartRepository) {
	    return (args) -> {
	    	
	    	    Set<Item> items = new HashSet<Item>();
	    	    
	    	    categoryRepository.save(new Category(null, "Electronics", 10.0));
	    	    categoryRepository.save(new Category(null, "Books", 5.0));
	    	    categoryRepository.save(new Category(null, "Clothing", 15.0));
	    	    
	    	    itemRepository.save(new Item(null, "Laptop", 449.99, 1, categoryRepository.getReferenceById(1L)));
	    	    itemRepository.save(new Item(null, "Clean Code", 19.99, 2, categoryRepository.getReferenceById(2L)));
	    	    itemRepository.save(new Item(null, "Short", 31.00, 4, categoryRepository.getReferenceById(3L)));
	    	    
	    	    items.addAll(itemRepository.findAll());
	    	    cartRepository.save(new Cart(null, items));
	    	    
	    	    
	    	    CartPriceDetails cartPriceDetails = cartController.getShoppingCartPriceDetailsById(1L, 8.5).get();                               
	            
	            System.out.println("Subtotal (before tax) : " +cartPriceDetails.getCartSubtotalBeforTax());
	            System.out.println("Sales tax amount      : " +cartPriceDetails.getCartSalesTaxAmount());
	            System.out.println("Total cost (after tax): " +cartPriceDetails.getCartTotalCostAfterTax());
	  	      
	            
	        };
	  }
}
