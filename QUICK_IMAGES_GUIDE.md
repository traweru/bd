# 🖼️ Быстрое руководство по изображениям товаров

## 📍 Куда загружать

**Папка:** `backend/src/main/resources/static/images/products/`

## 🔗 Формат ссылки

После загрузки изображения `my-product.jpg` используйте:

```
http://localhost:8080/images/products/my-product.jpg
```

## ✅ Пример использования

1. **Загрузите изображение** в папку `backend/src/main/resources/static/images/products/`
   - Например: `reminisce-tshirt-1.jpg`

2. **Используйте ссылку** при добавлении товара:
   ```
   http://localhost:8080/images/products/reminisce-tshirt-1.jpg
   ```

3. **Для нескольких изображений** (массив):
   ```
   http://localhost:8080/images/products/reminisce-tshirt-1-front.jpg
   http://localhost:8080/images/products/reminisce-tshirt-1-back.jpg
   ```

## ⚠️ Важно

- После добавления изображений **перезапустите Spring Boot сервер**
- Проверьте доступность: откройте ссылку в браузере
- Используйте понятные имена файлов без пробелов

## 📖 Подробная инструкция

См. файл `IMAGES_GUIDE.md` для полной документации.
