package com.shopping.cart.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CartPriceDetails {
	private double cartSubtotalBeforTax;
	private double cartSalesTaxAmount;
	private double cartTotalCostAfterTax;
}
