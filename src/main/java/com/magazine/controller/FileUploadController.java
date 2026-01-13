package com.magazine.controller;

import com.magazine.service.MinIOService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('MANAGER')")
public class FileUploadController {
    
    private final MinIOService minIOService;
    
    public FileUploadController(MinIOService minIOService) {
        this.minIOService = minIOService;
    }
    
    @PostMapping("/upload")
    public ResponseEntity<Map<String, String>> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            
            // Проверяем тип файла (только изображения)
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Файл должен быть изображением");
                return ResponseEntity.badRequest().body(error);
            }
            
            String fileUrl = minIOService.uploadFile(file);
            
            Map<String, String> response = new HashMap<>();
            response.put("url", fileUrl);
            response.put("fileName", file.getOriginalFilename());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Ошибка загрузки файла: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
    
    @PostMapping("/upload/multiple")
    public ResponseEntity<Map<String, Object>> uploadMultipleFiles(@RequestParam("files") MultipartFile[] files) {
        try {
            List<String> urls = new ArrayList<>();
            List<String> errors = new ArrayList<>();
            
            for (MultipartFile file : files) {
                try {
                    if (!file.isEmpty()) {
                        String contentType = file.getContentType();
                        if (contentType != null && contentType.startsWith("image/")) {
                            String fileUrl = minIOService.uploadFile(file);
                            urls.add(fileUrl);
                        } else {
                            errors.add(file.getOriginalFilename() + " - не изображение");
                        }
                    }
                } catch (Exception e) {
                    errors.add(file.getOriginalFilename() + " - " + e.getMessage());
                }
            }
            
            Map<String, Object> response = new HashMap<>();
            response.put("urls", urls);
            if (!errors.isEmpty()) {
                response.put("errors", errors);
            }
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Ошибка загрузки файлов: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
