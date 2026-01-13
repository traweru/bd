# Подключение к PostgreSQL через pgAdmin

## Текущая конфигурация в application.properties:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/magazine_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

## Шаги для подключения в pgAdmin:

### 1. Откройте pgAdmin 4

### 2. Подключитесь к серверу PostgreSQL:

Если сервер уже добавлен:
- Разверните "Servers" в левой панели
- Выберите ваш сервер PostgreSQL

Если сервера нет:
1. Правой кнопкой на "Servers" → "Register" → "Server"
2. Во вкладке "General":
   - Name: `PostgreSQL Server` (или любое имя)
3. Во вкладке "Connection":
   - Host name/address: `localhost`
   - Port: `5432`
   - Maintenance database: `postgres`
   - Username: `postgres` (или ваш пользователь)
   - Password: ваш пароль PostgreSQL
4. Нажмите "Save"

### 3. Создайте базу данных magazine_db:

1. Правой кнопкой на "Databases" → "Create" → "Database"
2. Во вкладке "General":
   - Database: `magazine_db`
3. Во вкладке "Definition":
   - Owner: `postgres` (или ваш пользователь)
   - Encoding: `UTF8`
4. Нажмите "Save"

### 4. Проверьте подключение:

После запуска Spring Boot приложения:
1. Раскройте `magazine_db` → "Schemas" → "public" → "Tables"
2. Должны появиться таблицы:
   - users
   - products
   - cart_items
   - favorites
   - orders
   - order_items

### 5. Обновите application.properties:

Если ваш пароль PostgreSQL не `postgres`, измените в файле:
`backend/src/main/resources/application.properties`

```properties
spring.datasource.password=ваш_реальный_пароль
```

### 6. Просмотр данных:

В pgAdmin:
1. Выберите таблицу (например, `products`)
2. Правой кнопкой → "View/Edit Data" → "All Rows"
3. Или используйте Query Tool для выполнения SQL запросов

## Полезные SQL запросы:

```sql
-- Подключитесь к базе magazine_db
-- Выберите Query Tool

-- Посмотреть все таблицы
SELECT table_name 
FROM information_schema.tables 
WHERE table_schema = 'public';

-- Посмотреть все продукты
SELECT * FROM products;

-- Посмотреть всех пользователей (пароли захешированы)
SELECT id, email, first_name, last_name FROM users;

-- Посмотреть избранное пользователя
SELECT f.id, u.email, p.name 
FROM favorites f
JOIN users u ON f.user_id = u.id
JOIN products p ON f.product_id = p.id;

-- Посмотреть корзину пользователя
SELECT ci.id, u.email, p.name, ci.quantity, p.price
FROM cart_items ci
JOIN users u ON ci.user_id = u.id
JOIN products p ON ci.product_id = p.id;
```
