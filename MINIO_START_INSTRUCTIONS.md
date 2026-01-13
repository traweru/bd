# ⚠️ ВАЖНО: Запуск MinIO перед запуском бэкенда

## Проблема

Если вы видите ошибку:
```
The request signature we calculated does not match the signature you provided
```

Это означает, что **MinIO не запущен**.

## Решение

### 1. Запустите MinIO через Docker Compose

Откройте терминал в корне проекта (где находится `docker-compose.yml`) и выполните:

```powershell
docker-compose up -d
```

Это запустит MinIO на:
- **API**: http://localhost:9000
- **Web Console**: http://localhost:9001

### 2. Проверьте, что MinIO запущен

```powershell
docker ps
```

Должен быть контейнер `magazine-minio` в статусе `Up`.

### 3. Теперь запускайте бэкенд

После запуска MinIO, бэкенд сможет подключиться и создаст bucket `magazine-products` автоматически.

## Проверка работы MinIO

Откройте в браузере: http://localhost:9001

**Логин:** `minioadmin`  
**Пароль:** `minioadmin123`

## Остановка MinIO

```powershell
docker-compose down
```

## Если MinIO уже запущен, но ошибка сохраняется

1. Проверьте credentials в `application.properties`:
   ```properties
   minio.access-key=minioadmin
   minio.secret-key=minioadmin123
   ```

2. Перезапустите MinIO:
   ```powershell
   docker-compose restart
   ```
