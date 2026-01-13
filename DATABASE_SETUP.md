# Настройка PostgreSQL для проекта

## Установка PostgreSQL

### Windows:
1. Скачайте PostgreSQL с официального сайта: https://www.postgresql.org/download/windows/
2. Или используйте установщик через winget:
   ```powershell
   winget install PostgreSQL.PostgreSQL
   ```

### Установка через winget:
```powershell
winget install PostgreSQL.PostgreSQL
```

## Создание базы данных

### Вариант 1: Через pgAdmin (графический интерфейс)

1. Откройте pgAdmin
2. Подключитесь к серверу PostgreSQL (обычно localhost)
3. Правой кнопкой на "Databases" → "Create" → "Database"
4. Имя базы данных: `magazine_db`
5. Owner: `postgres` (или ваш пользователь)
6. Нажмите "Save"

### Вариант 2: Через командную строку (psql)

```bash
# Войдите в psql
psql -U postgres

# Создайте базу данных
CREATE DATABASE magazine_db;

# Выйдите
\q
```

### Вариант 3: Через PowerShell

```powershell
# Если PostgreSQL установлен в PATH
psql -U postgres -c "CREATE DATABASE magazine_db;"
```

## Настройка application.properties

Файл `backend/src/main/resources/application.properties` уже настроен для PostgreSQL:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/magazine_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### Если ваш пароль другой, измените:
```properties
spring.datasource.password=ваш_пароль
```

## Проверка подключения

После запуска Spring Boot приложения:
1. Таблицы создадутся автоматически (spring.jpa.hibernate.ddl-auto=update)
2. Тестовые данные загрузятся через DataInitializer
3. Проверьте в pgAdmin, что таблицы созданы:
   - users
   - products
   - cart_items
   - favorites
   - orders
   - order_items

## Использование H2 для разработки (опционально)

Если хотите использовать H2 вместо PostgreSQL для быстрой разработки:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Или добавьте в VM options:
```
-Dspring.profiles.active=dev
```

## Просмотр данных в pgAdmin

1. Откройте pgAdmin
2. Подключитесь к серверу
3. Выберите базу данных `magazine_db`
4. Раскройте "Schemas" → "public" → "Tables"
5. Правой кнопкой на таблицу → "View/Edit Data" → "All Rows"

## Полезные команды psql

```sql
-- Подключиться к базе данных
\c magazine_db

-- Посмотреть все таблицы
\dt

-- Посмотреть структуру таблицы
\d products

-- Посмотреть данные
SELECT * FROM products;

-- Очистить все данные (осторожно!)
TRUNCATE TABLE products, users, cart_items, favorites, orders, order_items CASCADE;
```
