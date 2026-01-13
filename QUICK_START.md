# 🚀 БЫСТРЫЙ ЗАПУСК БЭКЕНДА

## ❌ Проблема: Бэкенд не запущен

Ошибка: `ERR_CONNECTION_REFUSED` на `http://localhost:8080`

## ✅ Решение (выберите один способ):

### Способ 1: IntelliJ IDEA (САМЫЙ ПРОСТОЙ) ⭐

1. Откройте **IntelliJ IDEA**
2. **File → Open** → выберите папку `backend`
3. Подождите, пока IDEA синхронизирует Gradle проект (автоматически)
4. Найдите файл: `src/main/java/com/magazine/MagazineApplication.java`
5. **Правой кнопкой** на файл → **Run 'MagazineApplication'**
6. Готово! Бэкенд запущен на `http://localhost:8080`

### Способ 2: Установить Gradle и запустить через командную строку

1. Скачайте Gradle: https://gradle.org/releases/
2. Распакуйте в `C:\gradle`
3. Добавьте в PATH: `C:\gradle\bin`
4. Выполните в папке `backend`:
   ```powershell
   gradle wrapper
   .\gradlew.bat bootRun
   ```

### Способ 3: Использовать готовый Gradle Wrapper (если есть)

Если файл `gradlew.bat` существует в папке `backend`:
```powershell
cd backend
.\gradlew.bat bootRun
```

## 🔍 Проверка

После запуска откройте в браузере:
- http://localhost:8080/api/products

Должен вернуться JSON (не ошибка ERR_CONNECTION_REFUSED)

## ⚠️ Важно

- Java 17 должна быть установлена (у вас установлена ✅)
- PostgreSQL должна быть запущена (если используете PostgreSQL)
- Порт 8080 должен быть свободен
