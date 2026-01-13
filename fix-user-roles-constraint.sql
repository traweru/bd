-- Исправление constraint для роли MANAGER в PostgreSQL
-- Выполните этот SQL в pgAdmin или через psql

-- Удаляем старый constraint (если он существует)
ALTER TABLE user_roles DROP CONSTRAINT IF EXISTS user_roles_role_check;

-- Создаем новый constraint с ролью MANAGER
ALTER TABLE user_roles ADD CONSTRAINT user_roles_role_check 
    CHECK (role IN ('USER', 'ADMIN', 'MANAGER'));
