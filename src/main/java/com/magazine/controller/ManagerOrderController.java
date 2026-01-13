package com.magazine.controller;

import com.magazine.dto.DisputeResolutionRequest;
import com.magazine.dto.OrderDTO;
import com.magazine.entity.Order;
import com.magazine.service.ManagerOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager/orders")
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('MANAGER')")
public class ManagerOrderController {
    
    private final ManagerOrderService managerOrderService;
    
    public ManagerOrderController(ManagerOrderService managerOrderService) {
        this.managerOrderService = managerOrderService;
    }
    
    @GetMapping
    public ResponseEntity<List<OrderDTO>> getAllOrders() {
        return ResponseEntity.ok(managerOrderService.getAllOrders());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long id) {
        try {
            OrderDTO order = managerOrderService.getOrderById(id);
            return ResponseEntity.ok(order);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/disputes")
    public ResponseEntity<List<OrderDTO>> getOrdersWithDisputes() {
        return ResponseEntity.ok(managerOrderService.getOrdersWithDisputes());
    }
    
    @PostMapping("/{id}/resolve-dispute")
    public ResponseEntity<OrderDTO> resolveDispute(@PathVariable Long id, 
                                                   @RequestBody DisputeResolutionRequest request) {
        try {
            OrderDTO order = managerOrderService.resolveDispute(id, request);
            return ResponseEntity.ok(order);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<OrderDTO> updateOrderStatus(@PathVariable Long id, 
                                                      @RequestBody Order.OrderStatus status) {
        try {
            OrderDTO order = managerOrderService.updateOrderStatus(id, status);
            return ResponseEntity.ok(order);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
