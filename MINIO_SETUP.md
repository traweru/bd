# Настройка MinIO для загрузки изображений

## Быстрый старт

### 1. Запустить MinIO в Docker

```powershell
docker-compose up -d
```

Это запустит MinIO на:
- **API**: http://localhost:9000
- **Console**: http://localhost:9001

### 2. Доступ к MinIO Console

Откройте в браузере: http://localhost:9001

**Логин:** `minioadmin`  
**Пароль:** `minioadmin123`

### 3. Проверка работы

После запуска бэкенда, bucket `magazine-products` создастся автоматически.

## Использование

### В форме добавления/редактирования товара:

1. Нажмите кнопку **"Выбрать файл"** для основного изображения
2. Выберите PNG/JPG файл
3. Файл автоматически загрузится в MinIO
4. URL автоматически заполнится в поле

### Для дополнительных изображений:

1. Нажмите кнопку **"Выбрать файлы"**
2. Выберите несколько файлов (можно выбрать несколько одновременно)
3. Файлы загружаются в MinIO
4. URL автоматически добавляются в поле

## Конфигурация

Настройки MinIO находятся в `backend/src/main/resources/application.properties`:

```properties
minio.endpoint=http://localhost:9000
minio.access-key=minioadmin
minio.secret-key=minioadmin123
minio.bucket-name=magazine-products
```

## Остановка MinIO

```powershell
docker-compose down
```

## Удаление данных MinIO

```powershell
docker-compose down -v
```

⚠️ **Внимание:** Это удалит все загруженные файлы!

## Доступ к файлам

Загруженные файлы доступны по URL вида:
```
http://localhost:9000/magazine-products/имя-файла
```

Файлы получают уникальные имена (UUID), чтобы избежать конфликтов.

## Безопасность

⚠️ **Важно для продакшена:**

1. Измените пароли MinIO (MINIO_ROOT_USER, MINIO_ROOT_PASSWORD)
2. Используйте HTTPS для MinIO
3. Настройте CORS для доступа с фронтенда
4. Используйте более безопасные credentials

## Troubleshooting

### MinIO не запускается:
- Проверьте, что порты 9000 и 9001 свободны
- Убедитесь, что Docker запущен

### Ошибка загрузки файлов:
- Проверьте, что MinIO запущен: `docker ps`
- Проверьте логи: `docker-compose logs minio`
- Убедитесь, что бэкенд подключен к MinIO (проверьте application.properties)
