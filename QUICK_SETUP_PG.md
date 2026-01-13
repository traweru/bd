# 🚀 Быстрая настройка PostgreSQL для Magazine

## ✅ Что уже установлено:
- ✅ pgAdmin 4
- ✅ PostgreSQL 17

## 📋 Быстрая настройка (3 шага):

### Шаг 1: Запустите pgAdmin 4
- Найдите "pgAdmin 4" в меню Пуск
- При первом запуске установите мастер-пароль (запомните!)

### Шаг 2: Подключитесь к PostgreSQL серверу

**Если сервер уже есть в списке:**
- Двойной клик на сервер
- Введите пароль пользователя postgres
- (Пароль, который вы указывали при установке PostgreSQL)

**Если сервера нет:**
1. Правой кнопкой на "Servers" → "Register" → "Server"
2. Вкладка "General": Name = `Local PostgreSQL`
3. Вкладка "Connection":
   - Host: `localhost`
   - Port: `5432`
   - Database: `postgres`
   - Username: `postgres`
   - Password: **ваш пароль PostgreSQL** (который вы указывали при установке)
   - ✅ Поставьте галочку "Save password"
4. Нажмите "Save"

### Шаг 3: Создайте базу данных magazine_db

**Способ 1 - Через интерфейс:**
1. Правой кнопкой на "Databases" → "Create" → "Database"
2. Database name: `magazine_db`
3. Owner: `postgres`
4. Нажмите "Save"

**Способ 2 - Через SQL (Query Tool):**
1. Правой кнопкой на базе `postgres` → "Query Tool"
2. Вставьте и выполните (F5):
```sql
CREATE DATABASE magazine_db
    WITH 
    OWNER = postgres
    ENCODING = 'UTF8';
```

## 🔧 Обновите application.properties:

Откройте: `backend/src/main/resources/application.properties`

Раскомментируйте PostgreSQL и закомментируйте H2:
```properties
# Закомментируйте H2:
# spring.datasource.url=jdbc:h2:mem:magazinedb

# Раскомментируйте PostgreSQL:
spring.datasource.url=jdbc:postgresql://localhost:5432/magazine_db
spring.datasource.username=postgres
spring.datasource.password=ВАШ_ПАРОЛЬ_POSTGRESQL
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

## ✅ Готово!

После этого запустите бэкенд - таблицы создадутся автоматически!

```powershell
cd backend
$env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot"
$env:Path = "$env:JAVA_HOME\bin;$env:USERPROFILE\maven\apache-maven-3.9.5\bin;$env:Path"
mvn spring-boot:run
```

## 🔍 Проверка в pgAdmin:

После запуска бэкенда:
1. Обновите список таблиц (F5)
2. Разверните `magazine_db` → "Schemas" → "public" → "Tables"
3. Должны появиться: users, products, cart_items, favorites, orders, order_items
4. Правой кнопкой на `products` → "View/Edit Data" → должны быть 8 продуктов
