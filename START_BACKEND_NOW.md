# КАК ЗАПУСТИТЬ БЭКЕНД ПРЯМО СЕЙЧАС

## Быстрый способ (если установлен Gradle):

```powershell
cd backend
gradle bootRun
```

## Если Gradle не установлен:

### Вариант 1: Использовать IntelliJ IDEA (рекомендуется)
1. Откройте IntelliJ IDEA
2. File → Open → выберите папку `backend`
3. IDEA автоматически создаст Gradle Wrapper
4. Найдите `MagazineApplication.java`
5. Правой кнопкой → Run 'MagazineApplication'

### Вариант 2: Создать Gradle Wrapper вручную

```powershell
cd backend

# Если Gradle установлен глобально:
gradle wrapper

# Затем запустить:
.\gradlew.bat bootRun
```

### Вариант 3: Использовать Maven (если он установлен)

Проект также можно собрать через Maven, но нужно создать pom.xml из build.gradle

## Проверка запуска:

После запуска бэкенд будет доступен на: **http://localhost:8080**

Проверьте в браузере:
- http://localhost:8080/api/products (должен вернуть JSON или ошибку, но не ERR_CONNECTION_REFUSED)

## Если порт 8080 занят:

Используйте скрипт для освобождения порта:
```powershell
.\kill-port-8080.ps1
```
