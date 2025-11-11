package com.shopping.cart.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.shopping.cart.model.Cart;
import com.shopping.cart.model.Item;
import com.shopping.cart.model.Category;
import com.shopping.cart.repository.CartRepository;

public class CartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @InjectMocks
    private CartService cartService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void subtotal_calculated_correctly() {
        Category catA = new Category(1L, "Electronics", 10.0); 
        Category catB = new Category(2L, "Books", 5.0); 
        Category catC = new Category(2L, "Clothing",  15.0);

        Item a = new Item(1L, "Phone", 289.5, 2, catA);
        Item b = new Item(2L, "Book1", 29.0, 1, catB);
        Item c = new Item(2L, "Short", 29.0, 3, catC);
        Cart cart = new Cart(1L, Set.of(a, b, c));

        when(cartRepository.getReferenceById(1L)).thenReturn(cart);

        double subtotal = cartService.cartSubtotalBeforTax(1L);

        System.out.println(subtotal);
        assertEquals(622.6, subtotal, 1e-9);
    }

    @Test
    void subtotal_handles_null_cart_or_items() {
        when(cartRepository.getReferenceById(anyLong())).thenReturn(null);
        assertEquals(0.0, cartService.cartSubtotalBeforTax(99L), 1e-9);

        Cart emptyItemsCart = new Cart(2L, null);
        when(cartRepository.getReferenceById(2L)).thenReturn(emptyItemsCart);
        assertEquals(0.0, cartService.cartSubtotalBeforTax(2L), 1e-9);
    }

    @Test
    void tax_and_total_calculations() {
        double subtotal = 10.0;
        double tax = cartService.cartSalesTaxAmount(subtotal, 8.25);
        assertEquals(0.825, tax, 1e-9);

        double total = cartService.cartTotalCostAfterTax(subtotal, tax);
        assertEquals(10.825, total, 1e-9);
    }
}