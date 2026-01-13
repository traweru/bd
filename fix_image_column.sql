-- Исправление размера колонки image для поддержки длинных URL от MinIO
-- Выполните этот SQL скрипт в pgAdmin или через psql

ALTER TABLE products ALTER COLUMN image TYPE TEXT;
ALTER TABLE product_images ALTER COLUMN image_url TYPE TEXT;
