package com.shopping.cart.cartController;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.shopping.cart.model.CartPriceDetails;
import com.shopping.cart.service.CartService;

public class CartControllerTest {

    @Mock
    private CartService cartService;

    private CartController cartController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cartController = new CartController();
        cartController.setCartService(cartService); 
    }

    @Test
    void returns_cart_price_details_when_service_returns_value() {
        CartPriceDetails details = CartPriceDetails.builder()
                .cartSubtotalBeforTax(10.0)
                .cartSalesTaxAmount(0.825)
                .cartTotalCostAfterTax(10.825)
                .build();

        when(cartService.getShoppingCartPriceDetailsById(1L, 8.25)).thenReturn(details);

        Optional<CartPriceDetails> result = cartController.getShoppingCartPriceDetailsById(1L, 8.25);

        assertTrue(result.isPresent());
        assertEquals(10.0, result.get().getCartSubtotalBeforTax(), 1e-9);
        assertEquals(0.825, result.get().getCartSalesTaxAmount(), 1e-9);
        assertEquals(10.825, result.get().getCartTotalCostAfterTax(), 1e-9);
    }

    @Test
    void returns_empty_optional_when_service_returns_null() {
        when(cartService.getShoppingCartPriceDetailsById(99L, 5.0)).thenReturn(null);

        Optional<CartPriceDetails> result = cartController.getShoppingCartPriceDetailsById(99L, 5.0);

        assertFalse(result.isPresent());
    }
}
