# 🚀 Быстрый старт с pgAdmin

## ✅ pgAdmin 4 установлен!

## Первый запуск:

### 1. Откройте pgAdmin 4:
- Найдите "pgAdmin 4" в меню Пуск
- Или запустите из папки установки

### 2. При первом запуске:
- Вас попросят установить мастер-пароль (запомните его!)
- Это пароль для защиты сохраненных паролей в pgAdmin

### 3. Подключитесь к серверу PostgreSQL:

**Если сервер уже есть в списке:**
- Разверните его в левой панели
- Введите пароль при запросе

**Если сервера нет:**
1. Правой кнопкой на "Servers" → "Register" → "Server"
2. Вкладка "General":
   - Name: `Local PostgreSQL` (любое имя)
3. Вкладка "Connection":
   - Host name/address: `localhost`
   - Port: `5432`
   - Maintenance database: `postgres`
   - Username: `postgres` (или ваш пользователь)
   - Password: ваш пароль PostgreSQL
   - Поставьте галочку "Save password"
4. Нажмите "Save"

## ⚠️ Если PostgreSQL сервер не установлен:

Установите PostgreSQL:
```powershell
winget install PostgreSQL.PostgreSQL.17
```

Или скачайте с: https://www.postgresql.org/download/windows/

**При установке запомните пароль для пользователя postgres!**

## 📝 Создание базы данных magazine_db:

### Через pgAdmin:

1. Разверните сервер PostgreSQL
2. Правой кнопкой на "Databases" → "Create" → "Database"
3. Вкладка "General":
   - Database: `magazine_db`
4. Вкладка "Definition":
   - Owner: `postgres`
   - Encoding: `UTF8`
5. Нажмите "Save"

### Через Query Tool:

1. Правой кнопкой на базе данных `postgres` → "Query Tool"
2. Выполните:
```sql
CREATE DATABASE magazine_db
    WITH 
    OWNER = postgres
    ENCODING = 'UTF8'
    TABLESPACE = pg_default;
```

## 🔧 Обновление application.properties:

После создания базы данных обновите пароль в:
`backend/src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/magazine_db
spring.datasource.username=postgres
spring.datasource.password=ваш_пароль_postgresql
```

## ✅ Проверка:

После запуска Spring Boot:
1. В pgAdmin разверните `magazine_db` → "Schemas" → "public" → "Tables"
2. Должны появиться таблицы: users, products, cart_items, favorites, orders, order_items
