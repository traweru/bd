package com.magazine.controller;

import com.magazine.dto.OrderDTO;
import com.magazine.dto.OrderRequest;
import com.magazine.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    
    private final OrderService orderService;
    
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    
    @PostMapping
    public ResponseEntity<?> createOrder(Authentication authentication,
                                        @Valid @RequestBody OrderRequest request) {
        try {
            String email = authentication.getName();
            OrderDTO order = orderService.createOrder(email, request);
            return ResponseEntity.ok(order);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ошибка создания заказа: " + e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<List<OrderDTO>> getUserOrders(Authentication authentication) {
        // Email берется из JWT токена, поэтому каждый пользователь видит только свои заказы
        String email = authentication.getName();
        return ResponseEntity.ok(orderService.getUserOrders(email));
    }
    
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDTO> getOrderById(Authentication authentication,
                                                  @PathVariable Long orderId) {
        try {
            // Email берется из JWT токена, поэтому пользователь может получить только свой заказ
            String email = authentication.getName();
            OrderDTO order = orderService.getOrderById(email, orderId);
            return ResponseEntity.ok(order);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
