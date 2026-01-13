package com.magazine.service;

import com.magazine.dto.OrderDTO;
import com.magazine.entity.Order;
import com.magazine.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {
    
    private final OrderRepository orderRepository;
    
    public TransactionService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    
    public List<OrderDTO> getAllTransactions() {
        // Все заказы считаются транзакциями
        return orderRepository.findAllWithDetails().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<OrderDTO> getTransactionsByStatus(Order.OrderStatus status) {
        return orderRepository.findByStatusWithDetails(status).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    private OrderDTO toDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setUserId(order.getUser().getId());
        dto.setDeliveryMethod(order.getDeliveryMethod());
        dto.setComment(order.getComment());
        dto.setTotalPrice(order.getTotalPrice());
        dto.setStatus(order.getStatus());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setOrderItems(order.getOrderItems().stream()
                .map(item -> {
                    com.magazine.dto.OrderItemDTO itemDTO = new com.magazine.dto.OrderItemDTO();
                    com.magazine.dto.ProductDTO productDTO = new com.magazine.dto.ProductDTO();
                    productDTO.setId(item.getProduct().getId());
                    productDTO.setName(item.getProduct().getName());
                    productDTO.setPrice(item.getProduct().getPrice());
                    productDTO.setImage(item.getProduct().getImage());
                    productDTO.setBrand(item.getProduct().getBrand());
                    productDTO.setCategory(item.getProduct().getCategory());
                    itemDTO.setProduct(productDTO);
                    itemDTO.setQuantity(item.getQuantity());
                    itemDTO.setPrice(item.getPrice());
                    return itemDTO;
                })
                .collect(java.util.stream.Collectors.toList()));
        return dto;
    }
}
