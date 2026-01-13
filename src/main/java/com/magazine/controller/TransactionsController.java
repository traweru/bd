package com.magazine.controller;

import com.magazine.dto.OrderDTO;
import com.magazine.entity.Order;
import com.magazine.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager/transactions")
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('MANAGER')")
public class TransactionsController {
    
    private final TransactionService transactionService;
    
    public TransactionsController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }
    
    @GetMapping
    public ResponseEntity<List<OrderDTO>> getAllTransactions() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderDTO>> getTransactionsByStatus(@PathVariable Order.OrderStatus status) {
        return ResponseEntity.ok(transactionService.getTransactionsByStatus(status));
    }
}
