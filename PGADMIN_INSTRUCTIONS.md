# 📘 Инструкция по работе с pgAdmin

## ✅ PostgreSQL и pgAdmin установлены!

PostgreSQL сервер запущен на порту 5432.

## 🚀 Первые шаги в pgAdmin:

### 1. Откройте pgAdmin 4
- Найдите в меню Пуск: "pgAdmin 4"
- Откроется в браузере (обычно http://127.0.0.1:5050)

### 2. При первом запуске:
- Вас попросят установить **мастер-пароль** для pgAdmin
- Этот пароль нужен для защиты сохраненных паролей
- Запомните его!

### 3. Подключитесь к PostgreSQL серверу:

**Вариант A - Если сервер уже в списке:**
- Разверните "Servers" в левой панели
- Найдите ваш сервер PostgreSQL
- Двойной клик для подключения
- Введите пароль пользователя `postgres` (тот, который был при установке PostgreSQL)

**Вариант B - Если нужно добавить сервер:**
1. Правой кнопкой на "Servers" → "Register" → "Server"
2. Вкладка **"General"**:
   - Name: `Local PostgreSQL` (или любое имя)
3. Вкладка **"Connection"**:
   - Host name/address: `localhost`
   - Port: `5432`
   - Maintenance database: `postgres`
   - Username: `postgres`
   - Password: **ваш пароль PostgreSQL** ⚠️
   - ✅ Поставьте галочку "Save password"
4. Нажмите "Save"

### 4. Создайте базу данных magazine_db:

**Способ 1 - Через интерфейс (рекомендуется):**
1. Разверните сервер PostgreSQL
2. Правой кнопкой на "Databases" → "Create" → "Database"
3. Вкладка "General":
   - Database: `magazine_db`
4. Вкладка "Definition":
   - Owner: `postgres`
   - Encoding: `UTF8`
   - (Остальное оставьте по умолчанию)
5. Нажмите "Save"

**Способ 2 - Через SQL (Query Tool):**
1. Разверните сервер → Databases → `postgres`
2. Правой кнопкой на `postgres` → "Query Tool"
3. Вставьте SQL:
```sql
CREATE DATABASE magazine_db
    WITH 
    OWNER = postgres
    ENCODING = 'UTF8';
```
4. Нажмите F5 или кнопку "Execute" (▶️)

### 5. Обновите пароль в application.properties:

⚠️ **ВАЖНО:** Откройте `backend/src/main/resources/application.properties`

Измените строку с паролем на ваш реальный пароль PostgreSQL:
```properties
spring.datasource.password=ваш_реальный_пароль_от_postgres
```

Если вы забыли пароль, можно сбросить его через pgAdmin или переустановить PostgreSQL.

### 6. Запустите бэкенд:

```powershell
cd backend
$env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot"
$env:Path = "$env:JAVA_HOME\bin;$env:USERPROFILE\maven\apache-maven-3.9.5\bin;$env:Path"
mvn spring-boot:run
```

### 7. Проверьте создание таблиц в pgAdmin:

После запуска бэкенда:
1. Обновите список в pgAdmin (F5)
2. Разверните: `magazine_db` → "Schemas" → "public" → "Tables"
3. Должны появиться таблицы:
   - users
   - products
   - cart_items
   - favorites
   - orders
   - order_items

### 8. Просмотр данных:

**Просмотр всех продуктов:**
1. Правой кнопкой на таблицу `products`
2. "View/Edit Data" → "All Rows"
3. Должны быть 8 тестовых продуктов

**Выполнение SQL запросов:**
1. Правой кнопкой на базу данных `magazine_db`
2. "Query Tool"
3. Выполните SQL:
```sql
SELECT * FROM products;
SELECT * FROM users;
SELECT u.email, COUNT(f.id) as favorites_count 
FROM users u 
LEFT JOIN favorites f ON u.id = f.user_id 
GROUP BY u.id, u.email;
```

## 🔧 Если что-то не работает:

### Ошибка подключения к серверу:
- Проверьте, что PostgreSQL запущен: `netstat -ano | findstr :5432`
- Проверьте правильность пароля
- Попробуйте подключиться через localhost:5432

### База данных не создается:
- Убедитесь, что подключены к серверу
- Проверьте права пользователя postgres
- Попробуйте создать через SQL (Query Tool)

### Бэкенд не подключается:
- Проверьте пароль в application.properties
- Убедитесь, что база данных `magazine_db` создана
- Проверьте логи бэкенда на ошибки

---

**Готово!** Теперь у вас работает PostgreSQL с pgAdmin! 🎉
