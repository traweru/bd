package com.magazine.controller;

import com.magazine.dto.DeliverySettingsDTO;
import com.magazine.entity.Order;
import com.magazine.service.DeliverySettingsService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager/delivery-settings")
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('MANAGER')")
public class DeliverySettingsController {
    
    private final DeliverySettingsService deliverySettingsService;
    
    public DeliverySettingsController(DeliverySettingsService deliverySettingsService) {
        this.deliverySettingsService = deliverySettingsService;
    }
    
    @GetMapping
    public ResponseEntity<List<DeliverySettingsDTO>> getAllSettings() {
        return ResponseEntity.ok(deliverySettingsService.getAllSettings());
    }
    
    @GetMapping("/method/{method}")
    public ResponseEntity<DeliverySettingsDTO> getSettingByMethod(@PathVariable Order.DeliveryMethod method) {
        try {
            DeliverySettingsDTO settings = deliverySettingsService.getSettingByMethod(method);
            return ResponseEntity.ok(settings);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping
    public ResponseEntity<DeliverySettingsDTO> createOrUpdateSetting(@RequestBody DeliverySettingsDTO request) {
        try {
            DeliverySettingsDTO settings = deliverySettingsService.createOrUpdateSetting(
                request.getDeliveryMethod(), 
                request.getPrice(), 
                request.getDescription()
            );
            return ResponseEntity.ok(settings);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSetting(@PathVariable Long id) {
        try {
            deliverySettingsService.deleteSetting(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
