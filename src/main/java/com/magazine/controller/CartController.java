package com.magazine.controller;

import com.magazine.dto.CartItemDTO;
import com.magazine.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {
    
    private final CartService cartService;
    
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }
    
    @GetMapping
    public ResponseEntity<List<CartItemDTO>> getCart(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(cartService.getCart(email));
    }
    
    @PostMapping("/add/{productId}")
    public ResponseEntity<?> addToCart(Authentication authentication, 
                                       @PathVariable Long productId) {
        try {
            String email = authentication.getName();
            CartItemDTO cartItem = cartService.addToCart(email, productId);
            return ResponseEntity.ok(cartItem);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/remove/{productId}")
    public ResponseEntity<?> removeFromCart(Authentication authentication,
                                            @PathVariable Long productId) {
        try {
            String email = authentication.getName();
            cartService.removeFromCart(email, productId);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/update/{productId}")
    public ResponseEntity<?> updateQuantity(Authentication authentication,
                                            @PathVariable Long productId,
                                            @RequestBody Map<String, Integer> request) {
        try {
            String email = authentication.getName();
            Integer quantity = request.get("quantity");
            if (quantity == null || quantity <= 0) {
                // Удаляем товар, если количество <= 0
                cartService.removeFromCart(email, productId);
                return ResponseEntity.ok().build();
            }
            CartItemDTO cartItem = cartService.updateQuantity(email, productId, quantity);
            return ResponseEntity.ok(cartItem);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearCart(Authentication authentication) {
        String email = authentication.getName();
        cartService.clearCart(email);
        return ResponseEntity.ok().build();
    }
}
