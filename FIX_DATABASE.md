# ИСПРАВЛЕНИЕ БАЗЫ ДАННЫХ

## Проблема
Бэкенд не запускается из-за ограничения (constraint) в базе данных PostgreSQL, которое не позволяет добавить роль MANAGER.

## Решение

### Вариант 1: Через pgAdmin (РЕКОМЕНДУЕТСЯ)

1. Откройте pgAdmin 4
2. Подключитесь к серверу PostgreSQL (пароль: 221387)
3. Выберите базу данных `magazine_db`
4. Откройте Query Tool (инструмент запросов)
5. Выполните следующие SQL команды:

```sql
-- Удаляем старый constraint
ALTER TABLE user_roles DROP CONSTRAINT IF EXISTS user_roles_role_check;

-- Создаем новый constraint с ролью MANAGER
ALTER TABLE user_roles ADD CONSTRAINT user_roles_role_check 
    CHECK (role IN ('USER', 'ADMIN', 'MANAGER'));
```

6. Нажмите Execute (F5)
7. Перезапустите бэкенд

### Вариант 2: Через командную строку

```bash
# Установите переменную окружения с паролем
set PGPASSWORD=221387

# Выполните SQL (замените путь к psql на свой)
"C:\Program Files\PostgreSQL\17\bin\psql.exe" -U postgres -d magazine_db -f fix-user-roles-constraint.sql
```

## После исправления

1. Перезапустите бэкенд:
   ```bash
   cd backend
   .\START_BACKEND.bat
   ```

2. Проверьте, что бэкенд запустился на порту 8080

3. Менеджер будет создан автоматически при следующем запуске с:
   - Email: manager@magazine.com
   - Пароль: manager123
