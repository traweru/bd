package com.magazine.dto;

import com.magazine.entity.Order;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequest {
    // Поля firstName, lastName, phone, email не обязательны,
    // так как пользователь берется из Authentication
    private String firstName;
    private String lastName;
    private String phone;
    private String email;

    @NotNull(message = "Способ доставки обязателен")
    private Order.DeliveryMethod deliveryMethod;

    private String comment;
    
    private String deliveryAddress;
}
