package com.shopping.cart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopping.cart.model.Cart;
import com.shopping.cart.model.CartPriceDetails;
import com.shopping.cart.model.Item;
import com.shopping.cart.repository.CartRepository;

@Service
public class CartService {

  @Autowired
  private  CartRepository cartRepository;

  
  public CartPriceDetails getShoppingCartPriceDetailsById(Long cartId, double salesTaxRate) {
	  double subtotalBeforTax = cartSubtotalBeforTax(cartId);
	  double cartSalesTaxAmount = cartSalesTaxAmount(subtotalBeforTax, salesTaxRate);
	  return CartPriceDetails.builder()
			  .cartSubtotalBeforTax(subtotalBeforTax)
			  .cartSalesTaxAmount(cartSalesTaxAmount)
			  .cartTotalCostAfterTax(cartTotalCostAfterTax(subtotalBeforTax,cartSalesTaxAmount))
			  .build();
  }
  
  public double cartSubtotalBeforTax(Long cartId) {
    Cart cart = cartRepository.getReferenceById(cartId);
    if (cart == null || cart.getItems() == null) {
      return 0.0;
    }
    return cart.getItems().stream()
                 .mapToDouble(item -> applayCategoryDiscount(item, item.getPrice() * item.getQuantity()))
                 .sum();
  }
  
  public double applayCategoryDiscount(Item item, double subtotalByItemDiscount){   
	    if (item == null || item.getCategory() == null) {
	      return 0.0;
	    }
	    return subtotalByItemDiscount - subtotalByItemDiscount * (item.getCategory().getDiscountPercentage()/100); 
 }
  

  public double cartSalesTaxAmount(double subtotalBeforTax, double salesTaxRate) {   
    return subtotalBeforTax * (salesTaxRate / 100) ;
  }
  
  public double cartTotalCostAfterTax(double subtotalBeforTax, double salesTaxAmount) {   
    return subtotalBeforTax + salesTaxAmount;
  }
  
}