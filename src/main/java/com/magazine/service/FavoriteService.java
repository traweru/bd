package com.magazine.service;

import com.magazine.dto.ProductDTO;
import com.magazine.entity.Favorite;
import com.magazine.entity.Product;
import com.magazine.entity.User;
import com.magazine.repository.FavoriteRepository;
import com.magazine.repository.ProductRepository;
import com.magazine.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FavoriteService {
    
    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    
    public FavoriteService(FavoriteRepository favoriteRepository,
                           UserRepository userRepository,
                           ProductRepository productRepository) {
        this.favoriteRepository = favoriteRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }
    
    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
    }
    
    public List<ProductDTO> getFavorites(String email) {
        User user = getUserByEmail(email);
        return favoriteRepository.findByUserWithProduct(user).stream()
                .map(favorite -> toProductDTO(favorite.getProduct()))
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void addToFavorites(String email, Long productId) {
        User user = getUserByEmail(email);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Продукт не найден"));
        
        if (!favoriteRepository.existsByUserAndProductId(user, productId)) {
            Favorite favorite = new Favorite();
            favorite.setUser(user);
            favorite.setProduct(product);
            favoriteRepository.save(favorite);
        }
    }
    
    @Transactional
    public void removeFromFavorites(String email, Long productId) {
        User user = getUserByEmail(email);
        Favorite favorite = favoriteRepository.findByUserAndProductId(user, productId).orElse(null);
        // Если избранное уже удалено, это нормально - делаем операцию идемпотентной
        if (favorite != null) {
            favoriteRepository.delete(favorite);
        }
    }
    
    public boolean isFavorite(String email, Long productId) {
        User user = getUserByEmail(email);
        return favoriteRepository.existsByUserAndProductId(user, productId);
    }
    
    private ProductDTO toProductDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setImage(product.getImage());
        dto.setImages(product.getImages());
        dto.setBrand(product.getBrand());
        dto.setCategory(product.getCategory());
        dto.setSubcategory(product.getSubcategory());
        return dto;
    }
}
