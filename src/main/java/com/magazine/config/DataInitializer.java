package com.magazine.config;

import com.magazine.entity.Product;
import com.magazine.entity.User;
import com.magazine.repository.ProductRepository;
import com.magazine.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataInitializer {
    
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    public DataInitializer(ProductRepository productRepository, 
                          UserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    @PostConstruct
    public void init() {
        if (productRepository.count() == 0) {
            // Добавляем тестовые продукты
            Product product1 = new Product();
            product1.setName("Reminisce Serve The People T-Shirt");
            product1.setPrice(19000.0);
            product1.setImage("https://via.placeholder.com/400x400?text=T-Shirt+1");
            product1.setDescription("Черная футболка с красными китайскими иероглифами на передней части");
            product1.setBrand("Reminisce");
            product1.setCategory("Одежда");
            product1.setSubcategory("Футболки и лонгсливы");
            product1.setImages(Arrays.asList(
                "https://via.placeholder.com/800x800?text=T-Shirt+1+Front",
                "https://via.placeholder.com/800x800?text=T-Shirt+1+Back"
            ));
            
            Product product2 = new Product();
            product2.setName("Reminisce Medieval Longsleeve");
            product2.setPrice(22000.0);
            product2.setImage("https://via.placeholder.com/400x400?text=Longsleeve");
            product2.setDescription("Темно-серая футболка с длинными рукавами с графическим принтом");
            product2.setBrand("Reminisce");
            product2.setCategory("Одежда");
            product2.setSubcategory("Футболки и лонгсливы");
            product2.setImages(Arrays.asList(
                "https://via.placeholder.com/800x800?text=Longsleeve+Front",
                "https://via.placeholder.com/800x800?text=Longsleeve+Back"
            ));
            
            Product product3 = new Product();
            product3.setName("Reminisce Gray Death Route Cotton T-Shirt");
            product3.setPrice(19000.0);
            product3.setImage("https://via.placeholder.com/400x400?text=T-Shirt+2");
            product3.setDescription("Коричневая футболка с белым звездным принтом на передней части");
            product3.setBrand("Reminisce");
            product3.setCategory("Одежда");
            product3.setSubcategory("Футболки и лонгсливы");
            product3.setImages(Arrays.asList(
                "https://via.placeholder.com/800x800?text=T-Shirt+2+Front",
                "https://via.placeholder.com/800x800?text=T-Shirt+2+Back"
            ));
            
            Product product4 = new Product();
            product4.setName("Reminisce Poppy T-Shirt");
            product4.setPrice(11000.0);
            product4.setImage("https://via.placeholder.com/400x400?text=Poppy+T-Shirt");
            product4.setDescription("Черная футболка с детализированным белым принтом мака на передней части");
            product4.setBrand("Reminisce");
            product4.setCategory("Одежда");
            product4.setSubcategory("Футболки и лонгсливы");
            product4.setImages(Arrays.asList(
                "https://via.placeholder.com/800x800?text=Poppy+Front",
                "https://via.placeholder.com/800x800?text=Poppy+Back"
            ));
            
            Product product5 = new Product();
            product5.setName("OPIUM T-Shirt");
            product5.setPrice(15000.0);
            product5.setImage("https://via.placeholder.com/400x400?text=OPIUM+T-Shirt");
            product5.setDescription("Черная футболка с белым стилизованным текстом OPIUM");
            product5.setBrand("OPIUM");
            product5.setCategory("Одежда");
            product5.setSubcategory("Футболки и лонгсливы");
            product5.setImages(Arrays.asList(
                "https://via.placeholder.com/800x800?text=OPIUM+T-Shirt+Front",
                "https://via.placeholder.com/800x800?text=OPIUM+T-Shirt+Back"
            ));
            
            Product product6 = new Product();
            product6.setName("Longsleeve Graphic");
            product6.setPrice(24000.0);
            product6.setImage("https://via.placeholder.com/400x400?text=Longsleeve+Graphic");
            product6.setDescription("Красно-коричневая футболка с длинными рукавами с темным графическим принтом");
            product6.setBrand("Unknown");
            product6.setCategory("Одежда");
            product6.setSubcategory("Футболки и лонгсливы");
            product6.setImages(Arrays.asList(
                "https://via.placeholder.com/800x800?text=Graphic+Front",
                "https://via.placeholder.com/800x800?text=Graphic+Back"
            ));
            
            Product product7 = new Product();
            product7.setName("OPIUM Hoodie");
            product7.setPrice(35000.0);
            product7.setImage("https://via.placeholder.com/400x400?text=OPIUM+Hoodie");
            product7.setDescription("Черная толстовка с белым стилизованным текстом OPIUM");
            product7.setBrand("OPIUM");
            product7.setCategory("Одежда");
            product7.setSubcategory("Свитшоты и худи");
            product7.setImages(Arrays.asList(
                "https://via.placeholder.com/800x800?text=OPIUM+Hoodie+Front",
                "https://via.placeholder.com/800x800?text=OPIUM+Hoodie+Back"
            ));
            
            Product product8 = new Product();
            product8.setName("Chunky Loafer Shoes");
            product8.setPrice(45000.0);
            product8.setImage("https://via.placeholder.com/400x400?text=Chunky+Loafer");
            product8.setDescription("Черные массивные лоферы с толстой подошвой");
            product8.setBrand("Unknown");
            product8.setCategory("Обувь");
            product8.setImages(Arrays.asList(
                "https://via.placeholder.com/800x800?text=Loafer+Side",
                "https://via.placeholder.com/800x800?text=Loafer+Top"
            ));
            
            productRepository.saveAll(Arrays.asList(
                product1, product2, product3, product4, 
                product5, product6, product7, product8
            ));
        }
        
        // Создаем или восстанавливаем тестового менеджера
        // ВАЖНО: Сначала выполните SQL из fix-user-roles-constraint.sql в базе данных!
        try {
            String testManagerEmail = "manager@magazine.com";
            User manager = userRepository.findByEmail(testManagerEmail).orElse(null);
            
            if (manager == null) {
                // Создаем нового менеджера
                manager = new User();
                manager.setEmail(testManagerEmail);
                manager.setPassword(passwordEncoder.encode("manager123"));
                manager.setFirstName("Менеджер");
                manager.setLastName("Тестовый");
                manager.setPhone("+79001234567");
                manager.getRoles().add(User.Role.MANAGER);
                manager.getRoles().add(User.Role.USER);
            } else {
                // Восстанавливаем роль MANAGER если она была удалена
                if (!manager.getRoles().contains(User.Role.MANAGER)) {
                    manager.getRoles().add(User.Role.MANAGER);
                }
                // Убеждаемся что есть и роль USER
                if (!manager.getRoles().contains(User.Role.USER)) {
                    manager.getRoles().add(User.Role.USER);
                }
            }
            userRepository.save(manager);
        } catch (Exception e) {
            System.err.println("Не удалось создать/восстановить менеджера. Выполните SQL из fix-user-roles-constraint.sql в базе данных: " + e.getMessage());
        }
    }
}
