package com.magazine.service;

import com.magazine.dto.DeliverySettingsDTO;
import com.magazine.entity.DeliverySettings;
import com.magazine.entity.Order;
import com.magazine.repository.DeliverySettingsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeliverySettingsService {
    
    private final DeliverySettingsRepository deliverySettingsRepository;
    
    public DeliverySettingsService(DeliverySettingsRepository deliverySettingsRepository) {
        this.deliverySettingsRepository = deliverySettingsRepository;
    }
    
    public List<DeliverySettingsDTO> getAllSettings() {
        return deliverySettingsRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public DeliverySettingsDTO getSettingByMethod(Order.DeliveryMethod method) {
        DeliverySettings settings = deliverySettingsRepository.findByDeliveryMethod(method)
                .orElseThrow(() -> new RuntimeException("Настройки доставки не найдены"));
        return toDTO(settings);
    }
    
    @Transactional
    public DeliverySettingsDTO createOrUpdateSetting(Order.DeliveryMethod method, Double price, String description) {
        DeliverySettings settings = deliverySettingsRepository.findByDeliveryMethod(method)
                .orElse(new DeliverySettings());
        
        settings.setDeliveryMethod(method);
        settings.setPrice(price);
        settings.setDescription(description);
        
        settings = deliverySettingsRepository.save(settings);
        return toDTO(settings);
    }
    
    @Transactional
    public void deleteSetting(Long id) {
        if (!deliverySettingsRepository.existsById(id)) {
            throw new RuntimeException("Настройки доставки не найдены");
        }
        deliverySettingsRepository.deleteById(id);
    }
    
    private DeliverySettingsDTO toDTO(DeliverySettings settings) {
        DeliverySettingsDTO dto = new DeliverySettingsDTO();
        dto.setId(settings.getId());
        dto.setDeliveryMethod(settings.getDeliveryMethod());
        dto.setPrice(settings.getPrice());
        dto.setDescription(settings.getDescription());
        return dto;
    }
}
