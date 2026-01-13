# Исправление размера колонки image в базе данных

## Проблема

Ошибка: `значение не умещается в тип character varying(255)`

Presigned URL от MinIO превышает 255 символов, но колонка `image` в базе данных имеет тип `VARCHAR(255)`.

## Решение

Hibernate с `ddl-auto=update` может не обновлять существующие колонки. Нужно вручную изменить тип колонки в базе данных.

### Вариант 1: Через pgAdmin или psql (рекомендуется)

Выполните следующие SQL команды:

```sql
ALTER TABLE products ALTER COLUMN image TYPE TEXT;
ALTER TABLE product_images ALTER COLUMN image_url TYPE TEXT;
```

### Вариант 2: Через pgAdmin

1. Откройте pgAdmin
2. Подключитесь к базе данных `magazine_db`
3. Перейдите: Databases → magazine_db → Schemas → public → Tables → products → Columns
4. Правый клик на колонку `image` → Properties
5. Измените тип данных с `character varying(255)` на `text`
6. Нажмите Save
7. Повторите для таблицы `product_images`, колонка `image_url`

### После изменения

После изменения типа колонок перезапустите бэкенд. Проблема должна исчезнуть.
