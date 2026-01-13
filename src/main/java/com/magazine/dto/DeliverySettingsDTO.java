package com.magazine.dto;

import com.magazine.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliverySettingsDTO {
    private Long id;
    private Order.DeliveryMethod deliveryMethod;
    private Double price;
    private String description;
}
