package com.magazine.service;

import com.magazine.dto.OrderDTO;
import com.magazine.dto.OrderItemDTO;
import com.magazine.dto.OrderRequest;
import com.magazine.dto.ProductDTO;
import com.magazine.entity.*;
import com.magazine.repository.CartItemRepository;
import com.magazine.repository.OrderRepository;
import com.magazine.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;
    
    public OrderService(OrderRepository orderRepository,
                       UserRepository userRepository,
                       CartItemRepository cartItemRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.cartItemRepository = cartItemRepository;
    }
    
    @Transactional
    public OrderDTO createOrder(String email, OrderRequest request) {
        if (request.getDeliveryMethod() == null) {
            throw new RuntimeException("Способ доставки обязателен");
        }
        
        User user = getUserByEmail(email);
        List<CartItem> cartItems = cartItemRepository.findByUserWithProduct(user);
        
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Корзина пуста");
        }
        
        Order order = new Order();
        order.setUser(user);
        order.setDeliveryMethod(request.getDeliveryMethod());
        order.setComment(request.getComment());
        order.setDeliveryAddress(request.getDeliveryAddress());
        order.setDisputeStatus(Order.DisputeStatus.NONE);
        
        double totalPrice = 0.0;
        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getProduct().getPrice());
            order.getOrderItems().add(orderItem);
            totalPrice += orderItem.getPrice() * orderItem.getQuantity();
        }
        
        order.setTotalPrice(totalPrice);
        order = orderRepository.save(order);
        
        // Очищаем корзину после создания заказа
        cartItemRepository.deleteAll(cartItems);
        
        // Перезагружаем заказ с деталями для корректного DTO
        order = orderRepository.findByIdWithDetails(order.getId())
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        return toDTO(order);
    }
    
    /**
     * Получает список заказов пользователя.
     * Заказы фильтруются по пользователю, поэтому каждый пользователь видит только свои заказы.
     */
    public List<OrderDTO> getUserOrders(String email) {
        User user = getUserByEmail(email);
        // Фильтруем заказы по пользователю - возвращаем только заказы этого пользователя
        return orderRepository.findByUserWithDetails(user).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Получает заказ по ID с проверкой принадлежности пользователю.
     * Если заказ не принадлежит пользователю, выбрасывается исключение "Доступ запрещен".
     */
    public OrderDTO getOrderById(String email, Long orderId) {
        User user = getUserByEmail(email);
        Order order = orderRepository.findByIdWithDetails(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        
        // Проверяем, что заказ принадлежит пользователю - предотвращаем доступ к чужим заказам
        if (!order.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Доступ запрещен");
        }
        
        return toDTO(order);
    }
    
    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
    }
    
    private OrderDTO toDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setUserId(order.getUser().getId());
        dto.setDeliveryMethod(order.getDeliveryMethod());
        dto.setComment(order.getComment());
        dto.setDeliveryAddress(order.getDeliveryAddress());
        dto.setTotalPrice(order.getTotalPrice());
        // Добавляем информацию о пользователе из заказа
        dto.setFirstName(order.getUser().getFirstName());
        dto.setLastName(order.getUser().getLastName());
        dto.setPhone(order.getUser().getPhone());
        dto.setEmail(order.getUser().getEmail());
        dto.setStatus(order.getStatus());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setDisputeStatus(order.getDisputeStatus());
        dto.setDisputeReason(order.getDisputeReason());
        dto.setDisputeResolution(order.getDisputeResolution());
        
        List<OrderItemDTO> orderItemDTOs = order.getOrderItems().stream()
                .map(this::toOrderItemDTO)
                .collect(Collectors.toList());
        dto.setOrderItems(orderItemDTOs);
        
        return dto;
    }
    
    private OrderItemDTO toOrderItemDTO(OrderItem orderItem) {
        OrderItemDTO dto = new OrderItemDTO();
        dto.setId(orderItem.getId());
        dto.setQuantity(orderItem.getQuantity());
        dto.setPrice(orderItem.getPrice());
        
        Product product = orderItem.getProduct();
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
