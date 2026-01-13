-- SQL скрипт для создания базы данных magazine_db
-- Выполните в pgAdmin Query Tool (подключитесь к базе postgres)

-- Создание базы данных
CREATE DATABASE magazine_db
    WITH 
    OWNER = postgres
    ENCODING = 'UTF8'
    LC_COLLATE = 'Russian_Russia.1251'
    LC_CTYPE = 'Russian_Russia.1251'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1;

-- После создания базы данных подключитесь к ней и выполните:
-- (Таблицы создадутся автоматически при первом запуске Spring Boot)

-- Для проверки можно выполнить после запуска приложения:
-- SELECT * FROM products;
