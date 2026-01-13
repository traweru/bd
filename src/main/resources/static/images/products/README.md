# Папка для изображений товаров

## Куда загружать изображения

Загружайте изображения товаров в эту папку: `backend/src/main/resources/static/images/products/`

## Как использовать ссылки

После загрузки изображения, например `product-1.jpg`, используйте следующую ссылку:

```
http://localhost:8080/images/products/product-1.jpg
```

## Примеры

### Основное изображение товара:
```
http://localhost:8080/images/products/tshirt-1.jpg
```

### Дополнительные изображения (массив):
```
[
  "http://localhost:8080/images/products/tshirt-1-front.jpg",
  "http://localhost:8080/images/products/tshirt-1-back.jpg",
  "http://localhost:8080/images/products/tshirt-1-detail.jpg"
]
```

## Рекомендации

1. **Имена файлов**: Используйте понятные имена, например:
   - `reminisce-tshirt-1.jpg`
   - `nike-shoes-1.jpg`
   - `accessory-bag-1.jpg`

2. **Формат**: Рекомендуется использовать JPG или PNG

3. **Размер**: 
   - Основное изображение: 800x800px или больше
   - Миниатюры: 400x400px

4. **При добавлении товара через менеджера**:
   - Загрузите изображение в эту папку
   - Используйте ссылку вида: `http://localhost:8080/images/products/ваше-изображение.jpg`
   - Вставьте эту ссылку в поле "Изображение" при создании/редактировании товара

## Структура папок (опционально)

Вы можете организовать изображения по категориям:
```
products/
  ├── clothing/
  │   ├── tshirt-1.jpg
  │   └── hoodie-1.jpg
  ├── shoes/
  │   └── sneakers-1.jpg
  └── accessories/
      └── bag-1.jpg
```

В этом случае ссылки будут:
```
http://localhost:8080/images/products/clothing/tshirt-1.jpg
http://localhost:8080/images/products/shoes/sneakers-1.jpg
```
