# КРИТИЧЕСКИЕ ПРОБЛЕМЫ ПРОИЗВОДИТЕЛЬНОСТИ БАЗЫ ДАННЫХ

## Обнаружены множественные N+1 проблемы запросов к PostgreSQL

Все проблемы связаны с использованием LAZY загрузки (FetchType.LAZY) в Entity классах без использования JOIN FETCH в запросах, что приводит к выполнению сотен/тысяч отдельных SQL запросов вместо одного оптимизированного.

---

## 🚨 КРИТИЧЕСКИЕ ПРОБЛЕМЫ:

### 1. **ManagerOrderService.getAllOrders()** 
**Файл:** `backend/src/main/java/com/magazine/service/ManagerOrderService.java:22-26`

**Проблема:**
- Вызывает `orderRepository.findAll()` - 1 запрос для всех заказов
- В методе `toDTO()` (строка 68-96) для КАЖДОГО заказа:
  - `order.getUser()` - LAZY загрузка → **N запросов** для User
  - `order.getOrderItems()` - LAZY загрузка → **N запросов** для OrderItems  
  - В цикле `order.getOrderItems().stream()` для КАЖДОГО элемента:
    - `item.getProduct()` - LAZY загрузка → **N×M запросов** для Products (M = количество товаров в заказе)

**Пример:** Если 100 заказов, в каждом 3 товара:
- 1 запрос (findAll)
- 100 запросов (User для каждого заказа)
- 100 запросов (OrderItems для каждого заказа)
- 300 запросов (Product для каждого товара)
- **ИТОГО: 501 SQL запрос вместо 1-2!**

**Строки кода:**
```java
// Строка 22-26
public List<OrderDTO> getAllOrders() {
    return orderRepository.findAll().stream()  // ← 1 запрос
            .map(this::toDTO)                   // ← N+1 проблемы в toDTO()
            .collect(Collectors.toList());
}

// Строка 68-96 - toDTO() метод
private OrderDTO toDTO(Order order) {
    // ...
    dto.setUserId(order.getUser().getId());     // ← LAZY: отдельный запрос
    dto.setOrderItems(order.getOrderItems()     // ← LAZY: отдельный запрос
            .stream()
            .map(item -> {
                // ...
                productDTO.setId(item.getProduct().getId());     // ← LAZY: отдельный запрос для каждого товара
                productDTO.setName(item.getProduct().getName()); // ← уже загружен, но первый вызов - запрос
                // ...
            })
            .collect(...));
}
```

---

### 2. **ManagerOrderService.getOrdersWithDisputes()**
**Файл:** `backend/src/main/java/com/magazine/service/ManagerOrderService.java:34-39`

**Проблема:** Та же самая N+1 проблема, что и в `getAllOrders()`, но еще хуже - загружает ВСЕ заказы, затем фильтрует в памяти.

**Строки кода:**
```java
// Строка 34-39
public List<OrderDTO> getOrdersWithDisputes() {
    return orderRepository.findAll().stream()  // ← Загружает ВСЕ заказы!
            .filter(order -> order.getDisputeStatus() != null && 
                           order.getDisputeStatus() == Order.DisputeStatus.OPEN)
            .map(this::toDTO)  // ← Та же N+1 проблема
            .collect(Collectors.toList());
}
```

---

### 3. **TransactionService.getAllTransactions()**
**Файл:** `backend/src/main/java/com/magazine/service/TransactionService.java:20-25`

**Проблема:** Идентичная проблема N+1, как в ManagerOrderService.

**Строки кода:**
```java
// Строка 20-25
public List<OrderDTO> getAllTransactions() {
    return orderRepository.findAll().stream()  // ← 1 запрос
            .map(this::toDTO)                   // ← N+1 проблемы в toDTO()
            .collect(Collectors.toList());
}

// Строка 33-59 - toDTO() метод
private OrderDTO toDTO(Order order) {
    // ...
    dto.setUserId(order.getUser().getId());     // ← LAZY: отдельный запрос
    dto.setOrderItems(order.getOrderItems()     // ← LAZY: отдельный запрос
            .stream()
            .map(item -> {
                item.getProduct().getId();       // ← LAZY: отдельный запрос для каждого товара
                // ...
            })
            .collect(...));
}
```

---

### 4. **TransactionService.getTransactionsByStatus()**
**Файл:** `backend/src/main/java/com/magazine/service/TransactionService.java:27-31`

**Проблема:** Та же N+1 проблема при загрузке заказов по статусу.

---

### 5. **OrderService.getUserOrders()**
**Файл:** `backend/src/main/java/com/magazine/service/OrderService.java:76-82`

**Проблема:** 
- Вызывает `orderRepository.findByUserOrderByCreatedAtDesc(user)` - 1 запрос для заказов пользователя
- В `toDTO()` (строка 106-130) для КАЖДОГО заказа:
  - `order.getUser()` - LAZY загрузка → **N запросов**
  - `order.getOrderItems()` - LAZY загрузка → **N запросов**
  - В `toOrderItemDTO()` (строка 133-153) для КАЖДОГО товара:
    - `orderItem.getProduct()` - LAZY загрузка → **N×M запросов**

**Строки кода:**
```java
// Строка 76-82
public List<OrderDTO> getUserOrders(String email) {
    User user = getUserByEmail(email);
    return orderRepository.findByUserOrderByCreatedAtDesc(user).stream()  // ← 1 запрос
            .map(this::toDTO)  // ← N+1 проблемы
            .collect(Collectors.toList());
}

// Строка 106-130 - toDTO()
private OrderDTO toDTO(Order order) {
    // ...
    dto.setUserId(order.getUser().getId());          // ← LAZY
    dto.setFirstName(order.getUser().getFirstName()); // ← уже загружен, но первый вызов - запрос
    // ...
    List<OrderItemDTO> orderItemDTOs = order.getOrderItems().stream()  // ← LAZY
            .map(this::toOrderItemDTO)  // ← для каждого товара
            .collect(Collectors.toList());
}

// Строка 133-153 - toOrderItemDTO()
private OrderItemDTO toOrderItemDTO(OrderItem orderItem) {
    // ...
    Product product = orderItem.getProduct();  // ← LAZY: отдельный запрос для каждого товара
    // ...
}
```

---

### 6. **OrderService.getOrderById()**
**Файл:** `backend/src/main/java/com/magazine/service/OrderService.java:88-99`

**Проблема:** Та же N+1 проблема при загрузке одного заказа (но менее критична для одного заказа).

---

### 7. **CartService.getCart()**
**Файл:** `backend/src/main/java/com/magazine/service/CartService.java:37-42`

**Проблема:**
- Вызывает `cartItemRepository.findByUser(user)` - 1 запрос для CartItems
- В `toDTO()` (строка 96-115) для КАЖДОГО элемента корзины:
  - `cartItem.getProduct()` - LAZY загрузка → **N запросов** для Products

**Пример:** Если в корзине 10 товаров:
- 1 запрос (findByUser)
- 10 запросов (Product для каждого товара)
- **ИТОГО: 11 SQL запросов вместо 1-2!**

**Строки кода:**
```java
// Строка 37-42
public List<CartItemDTO> getCart(String email) {
    User user = getUserByEmail(email);
    return cartItemRepository.findByUser(user).stream()  // ← 1 запрос
            .map(this::toDTO)  // ← N+1 проблема
            .collect(Collectors.toList());
}

// Строка 96-115 - toDTO()
private CartItemDTO toDTO(CartItem cartItem) {
    // ...
    Product product = cartItem.getProduct();  // ← LAZY: отдельный запрос для каждого товара
    // ...
}
```

---

### 8. **FavoriteService.getFavorites()**
**Файл:** `backend/src/main/java/com/magazine/service/FavoriteService.java:36-41`

**Проблема:**
- Вызывает `favoriteRepository.findByUser(user)` - 1 запрос для Favorites
- В stream map для КАЖДОГО избранного:
  - `favorite.getProduct()` - LAZY загрузка → **N запросов** для Products

**Строки кода:**
```java
// Строка 36-41
public List<ProductDTO> getFavorites(String email) {
    User user = getUserByEmail(email);
    return favoriteRepository.findByUser(user).stream()  // ← 1 запрос
            .map(favorite -> toProductDTO(favorite.getProduct()))  // ← LAZY: отдельный запрос для каждого
            .collect(Collectors.toList());
}
```

---

### 9. **StatisticsService.getStatistics()** (Дополнительная проблема)
**Файл:** `backend/src/main/java/com/magazine/service/StatisticsService.java:28-59`

**Проблема:** 
- Вызывает `orderRepository.findAll()` **ДВАЖДЫ** (строки 36 и 42) - неэффективно
- Загружает все заказы в память дважды вместо одного запроса
- Также вызывает `productRepository.findAll()` (строка 50)

**Строки кода:**
```java
// Строка 28-59
public StatisticsDTO getStatistics() {
    // ...
    Double totalRevenue = orderRepository.findAll().stream()  // ← 1-й раз загружает ВСЕ заказы
            .mapToDouble(Order::getTotalPrice)
            .sum();
    
    Map<String, Long> ordersByStatus = orderRepository.findAll().stream()  // ← 2-й раз загружает ВСЕ заказы!
            .collect(Collectors.groupingBy(...));
    
    Map<String, Long> productsByCategory = productRepository.findAll().stream()  // ← загружает ВСЕ товары
            .filter(...)
            .collect(Collectors.groupingBy(...));
}
```

**Хотя это не N+1 проблема, но неэффективно:** загружает все заказы дважды, что увеличивает нагрузку на БД и использование памяти.

---

## 📊 ОЦЕНКА ВЛИЯНИЯ:

### Самая критическая проблема:
**ManagerOrderService.getAllOrders()** - при 100 заказах создает **500+ SQL запросов**!

### Частота вызовов:
- `getCart()` - вызывается при каждой загрузке страницы корзины
- `getUserOrders()` - вызывается при просмотре истории заказов
- `getAllOrders()` - вызывается при открытии админ-панели менеджера (КРИТИЧНО!)
- `getAllTransactions()` - вызывается при просмотре транзакций

### Результат:
- **Перегрузка PostgreSQL соединений**
- **Медленная работа админ-панели**
- **Таймауты запросов**
- **Падение производительности при увеличении данных**

---

## 🔍 ТЕХНИЧЕСКАЯ ПРИЧИНА:

Все Entity классы используют `FetchType.LAZY`:
- `CartItem.product` - LAZY
- `Order.user` - LAZY  
- `Order.orderItems` - LAZY
- `OrderItem.product` - LAZY
- `Favorite.product` - LAZY

Но в репозиториях НЕТ запросов с `JOIN FETCH`, которые бы загружали связанные сущности одним запросом.

---

## ✅ РЕШЕНИЕ (не применено по запросу):

Нужно добавить в репозитории методы с `@Query` и `JOIN FETCH`:

```java
@Query("SELECT o FROM Order o JOIN FETCH o.user JOIN FETCH o.orderItems oi JOIN FETCH oi.product")
List<Order> findAllWithDetails();

@Query("SELECT c FROM CartItem c JOIN FETCH c.product WHERE c.user = :user")
List<CartItem> findByUserWithProduct(User user);
```

И использовать эти методы вместо стандартных `findAll()`, `findByUser()` и т.д.
