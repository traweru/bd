package com.magazine.dto;

import com.magazine.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private Long id;
    private Long userId;
    private List<OrderItemDTO> orderItems;
    private Order.DeliveryMethod deliveryMethod;
    private String comment;
    private String deliveryAddress;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private Double totalPrice;
    private Order.OrderStatus status;
    private LocalDateTime createdAt;
    private Order.DisputeStatus disputeStatus;
    private String disputeReason;
    private String disputeResolution;
}
