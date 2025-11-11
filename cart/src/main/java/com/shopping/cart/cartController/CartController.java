package com.shopping.cart.cartController;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopping.cart.model.CartPriceDetails;
import com.shopping.cart.service.CartService;

import lombok.Setter;

@Setter
@RestController
@RequestMapping("/api")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping("/shoppingCartPriceDetais/{salesTaxRate}/{id}")
    public Optional<CartPriceDetails> getShoppingCartPriceDetailsById(@PathVariable("id") Long id,
            @PathVariable("salesTaxRate") double salesTaxRate) {
        return Optional.ofNullable(cartService.getShoppingCartPriceDetailsById(id, salesTaxRate));
    }
}