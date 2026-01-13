package com.magazine.service;

import com.magazine.dto.DisputeResolutionRequest;
import com.magazine.dto.OrderDTO;
import com.magazine.entity.Order;
import com.magazine.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ManagerOrderService {
    
    private final OrderRepository orderRepository;
    
    public ManagerOrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAllWithDetails().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public OrderDTO getOrderById(Long id) {
        Order order = orderRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        return toDTO(order);
    }
    
    public List<OrderDTO> getOrdersWithDisputes() {
        return orderRepository.findOrdersWithOpenDisputes().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public OrderDTO resolveDispute(Long orderId, DisputeResolutionRequest request) {
        Order order = orderRepository.findByIdWithDetails(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        
        if (order.getDisputeStatus() != Order.DisputeStatus.OPEN) {
            throw new RuntimeException("У заказа нет открытого спора");
        }
        
        order.setDisputeStatus(Order.DisputeStatus.RESOLVED);
        order.setDisputeResolution(request.getResolution());
        
        order = orderRepository.save(order);
        // Перезагружаем с деталями после сохранения для корректного DTO
        order = orderRepository.findByIdWithDetails(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        return toDTO(order);
    }
    
    @Transactional
    public OrderDTO updateOrderStatus(Long orderId, Order.OrderStatus status) {
        Order order = orderRepository.findByIdWithDetails(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        
        order.setStatus(status);
        order = orderRepository.save(order);
        // Перезагружаем с деталями после сохранения для корректного DTO
        order = orderRepository.findByIdWithDetails(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        return toDTO(order);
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
        dto.setDisputeStatus(order.getDisputeStatus());
        dto.setDisputeReason(order.getDisputeReason());
        dto.setDisputeResolution(order.getDisputeResolution());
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
