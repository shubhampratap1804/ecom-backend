package com.example.cart_service.controller;

import com.example.cart_service.dto.CartItemDTO;
import com.example.cart_service.request.AddCartItemRequest;
import com.example.cart_service.service.CartService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/cart")
public class CartController {

    private static final Logger log = LoggerFactory.getLogger(CartController.class);
    @Autowired
    private CartService cartService;

    @GetMapping("/{userId}")
    public ResponseEntity<?> getCart(@PathVariable Long userId) {
        try {
            List<CartItemDTO> response = cartService.getCartItems(userId);
            return ResponseEntity.ok(response);
        }catch (RuntimeException e){
         return ResponseEntity.ok("Cart is empty!");
        }catch (Exception e) {
            log.error("Error fetching cart: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to fetch cart");
        }
    }

    @PostMapping("/{userId}/items")
    public ResponseEntity<?> addItem(
            @PathVariable Long userId,
            @RequestBody AddCartItemRequest request) {
        try {
            cartService.addItem(userId, request.getProductId(), request.getQuantity());
            return ResponseEntity.ok("Item added to cart");
        } catch (Exception e) {
            log.error("Error adding item: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to add item");
        }
    }

    @PutMapping("/{userId}/items")
    public ResponseEntity<?> updateItem(
            @PathVariable Long userId,
            @RequestBody AddCartItemRequest request) {
        try {
            cartService.updateItemQuantity(userId, request.getProductId(), request.getQuantity());
            return ResponseEntity.ok("Item updated");
        } catch (Exception e) {
            log.error("Error updating item: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to update item");
        }
    }

    @DeleteMapping("/{userId}/items")
    public ResponseEntity<?> removeItem(
            @PathVariable Long userId,
            @RequestParam Long productId) {
        try {
            cartService.removeItem(userId, productId);
            return ResponseEntity.ok("Item removed");
        } catch (Exception e) {
            log.error("Error removing item: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to remove item");
        }
    }

    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<?> clearCart(@PathVariable Long userId) {
        try {
            cartService.clearCart(userId);
            return ResponseEntity.ok("Cart cleared");
        } catch (Exception e) {
            log.error("Error clearing cart: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to clear cart");
        }
    }
}
