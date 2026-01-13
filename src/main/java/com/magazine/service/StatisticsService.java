package com.magazine.service;

import com.magazine.dto.StatisticsDTO;
import com.magazine.entity.Order;
import com.magazine.repository.OrderRepository;
import com.magazine.repository.ProductRepository;
import com.magazine.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StatisticsService {
    
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    
    public StatisticsService(UserRepository userRepository,
                           ProductRepository productRepository,
                           OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }
    
    public StatisticsDTO getStatistics() {
        StatisticsDTO stats = new StatisticsDTO();
        
        stats.setTotalUsers(userRepository.count());
        stats.setTotalProducts(productRepository.count());
        stats.setTotalOrders(orderRepository.count());
        
        // Загружаем заказы один раз для всех вычислений
        List<Order> allOrders = orderRepository.findAll();
        
        // Общая выручка (сумма всех заказов)
        Double totalRevenue = allOrders.stream()
                .mapToDouble(Order::getTotalPrice)
                .sum();
        stats.setTotalRevenue(totalRevenue);
        
        // Заказы по статусам
        Map<String, Long> ordersByStatus = allOrders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getStatus().name(),
                        Collectors.counting()
                ));
        stats.setOrdersByStatus(ordersByStatus);
        
        // Товары по категориям
        Map<String, Long> productsByCategory = productRepository.findAll().stream()
                .filter(product -> product.getCategory() != null && !product.getCategory().isEmpty())
                .collect(Collectors.groupingBy(
                        product -> product.getCategory(),
                        Collectors.counting()
                ));
        stats.setProductsByCategory(productsByCategory);
        
        return stats;
    }
}
