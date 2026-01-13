package com.magazine.service;

import com.magazine.dto.CartItemDTO;
import com.magazine.dto.ProductDTO;
import com.magazine.entity.CartItem;
import com.magazine.entity.Product;
import com.magazine.entity.User;
import com.magazine.repository.CartItemRepository;
import com.magazine.repository.ProductRepository;
import com.magazine.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartService {
    
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    
    public CartService(CartItemRepository cartItemRepository,
                      UserRepository userRepository,
                      ProductRepository productRepository) {
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }
    
    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
    }
    
    public List<CartItemDTO> getCart(String email) {
        User user = getUserByEmail(email);
        return cartItemRepository.findByUserWithProduct(user).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public CartItemDTO addToCart(String email, Long productId) {
        User user = getUserByEmail(email);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Продукт не найден"));
        
        CartItem cartItem = cartItemRepository.findByUserAndProductId(user, productId)
                .orElse(null);
        
        if (cartItem != null) {
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        } else {
            cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQuantity(1);
        }
        
        cartItem = cartItemRepository.save(cartItem);
        return toDTO(cartItem);
    }
    
    @Transactional
    public void removeFromCart(String email, Long productId) {
        User user = getUserByEmail(email);
        CartItem cartItem = cartItemRepository.findByUserAndProductId(user, productId)
                .orElseThrow(() -> new RuntimeException("Элемент корзины не найден"));
        cartItemRepository.delete(cartItem);
    }
    
    @Transactional
    public CartItemDTO updateQuantity(String email, Long productId, Integer quantity) {
        if (quantity == null || quantity <= 0) {
            removeFromCart(email, productId);
            throw new RuntimeException("Товар удален из корзины");
        }
        
        User user = getUserByEmail(email);
        CartItem cartItem = cartItemRepository.findByUserAndProductId(user, productId)
                .orElseThrow(() -> new RuntimeException("Элемент корзины не найден"));
        
        cartItem.setQuantity(quantity);
        cartItem = cartItemRepository.save(cartItem);
        return toDTO(cartItem);
    }
    
    @Transactional
    public void clearCart(String email) {
        User user = getUserByEmail(email);
        cartItemRepository.deleteByUser(user);
    }
    
    private CartItemDTO toDTO(CartItem cartItem) {
        CartItemDTO dto = new CartItemDTO();
        dto.setId(cartItem.getId());
        dto.setQuantity(cartItem.getQuantity());
        
        Product product = cartItem.getProduct();
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(product.getId());
        productDTO.setName(product.getName());
        productDTO.setPrice(product.getPrice());
        productDTO.setDescription(product.getDescription());
        productDTO.setImage(product.getImage());
        productDTO.setImages(product.getImages());
        productDTO.setBrand(product.getBrand());
        productDTO.setCategory(product.getCategory());
        productDTO.setSubcategory(product.getSubcategory());
        dto.setProduct(productDTO);
        
        return dto;
    }
}
