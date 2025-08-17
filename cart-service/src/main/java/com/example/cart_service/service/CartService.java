package com.example.cart_service.service;

import com.example.cart_service.dto.CartItemDTO;

import java.util.List;

public interface CartService {
    List<CartItemDTO> getCartItems(Long userId);
    void addItem(Long userId, Long productId, Integer quantity);
    void updateItemQuantity(Long userId, Long productId, Integer quantity);
    void removeItem(Long userId, Long productId);
    void clearCart(Long userId);
}

