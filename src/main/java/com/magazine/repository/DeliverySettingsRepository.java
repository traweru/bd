package com.magazine.repository;

import com.magazine.entity.DeliverySettings;
import com.magazine.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DeliverySettingsRepository extends JpaRepository<DeliverySettings, Long> {
    Optional<DeliverySettings> findByDeliveryMethod(Order.DeliveryMethod deliveryMethod);
}
