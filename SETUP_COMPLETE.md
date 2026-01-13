# ✅ Настройка завершена!

## Что установлено:
- ✅ **pgAdmin 4** - версия 9.11
- ✅ **PostgreSQL 17** - сервер запущен на порту 5432

## 📋 Следующие шаги:

### 1. Откройте pgAdmin 4
   - Найдите в меню Пуск: "pgAdmin 4"
   - Установите мастер-пароль при первом запуске

### 2. Подключитесь к серверу
   - Host: `localhost`
   - Port: `5432`
   - Username: `postgres`
   - Password: **ваш пароль PostgreSQL** (который вы указывали при установке)

### 3. Создайте базу данных `magazine_db`
   - Правой кнопкой на "Databases" → "Create" → "Database"
   - Имя: `magazine_db`
   - Owner: `postgres`

### 4. Обновите пароль в application.properties
   Откройте: `backend/src/main/resources/application.properties`
   
   Измените строку:
   ```properties
   spring.datasource.password=ваш_реальный_пароль
   ```

### 5. Запустите бэкенд
   ```powershell
   cd backend
   $env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot"
   $env:Path = "$env:JAVA_HOME\bin;$env:USERPROFILE\maven\apache-maven-3.9.5\bin;$env:Path"
   mvn spring-boot:run
   ```

### 6. Проверьте в pgAdmin
   - После запуска бэкенда таблицы создадутся автоматически
   - Разверните `magazine_db` → "Schemas" → "public" → "Tables"
   - Должны появиться все таблицы!

## 📚 Полезные файлы:
- `backend/PGADMIN_INSTRUCTIONS.md` - подробная инструкция
- `backend/QUICK_SETUP_PG.md` - быстрый старт
- `backend/create-database-pgadmin.sql` - SQL для создания БД
