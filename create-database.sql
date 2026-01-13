-- SQL скрипт для создания базы данных Magazine
-- Выполните в psql или pgAdmin

-- Создание базы данных (если еще не создана)
CREATE DATABASE magazine_db
    WITH 
    OWNER = postgres
    ENCODING = 'UTF8'
    LC_COLLATE = 'Russian_Russia.1251'
    LC_CTYPE = 'Russian_Russia.1251'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1;

-- Подключитесь к созданной базе данных:
-- \c magazine_db

-- Таблицы будут созданы автоматически при первом запуске Spring Boot
-- благодаря настройке spring.jpa.hibernate.ddl-auto=update
