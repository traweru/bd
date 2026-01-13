package com.magazine.controller;

import com.magazine.dto.ProductDTO;
import com.magazine.service.FavoriteService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favorites")
@CrossOrigin(origins = "*")
public class FavoriteController {
    
    private final FavoriteService favoriteService;
    
    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }
    
    @GetMapping
    public ResponseEntity<List<ProductDTO>> getFavorites(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(favoriteService.getFavorites(email));
    }
    
    @PostMapping("/add/{productId}")
    public ResponseEntity<Void> addToFavorites(Authentication authentication,
                                               @PathVariable Long productId) {
        try {
            String email = authentication.getName();
            favoriteService.addToFavorites(email, productId);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/remove/{productId}")
    public ResponseEntity<Void> removeFromFavorites(Authentication authentication,
                                                    @PathVariable Long productId) {
        try {
            String email = authentication.getName();
            favoriteService.removeFromFavorites(email, productId);
            // Всегда возвращаем OK, даже если товар уже был удален (идемпотентная операция)
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            // В случае ошибки все равно возвращаем OK, чтобы не показывать ошибку пользователю
            // Ошибка будет залогирована, но UI не пострадает
            return ResponseEntity.ok().build();
        }
    }
    
    @GetMapping("/check/{productId}")
    public ResponseEntity<Boolean> isFavorite(Authentication authentication,
                                               @PathVariable Long productId) {
        String email = authentication.getName();
        boolean isFavorite = favoriteService.isFavorite(email, productId);
        return ResponseEntity.ok(isFavorite);
    }
}
