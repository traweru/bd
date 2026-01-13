# 🚀 Настройка проекта на Gradle

Проект успешно переведен на Gradle и готов к работе в IntelliJ IDEA.

## 📋 Быстрый старт

### 1. Откройте проект в IntelliJ IDEA

1. Запустите IntelliJ IDEA
2. Выберите **File → Open**
3. Выберите папку `backend` проекта
4. IntelliJ IDEA автоматически определит проект как Gradle и начнет импорт

### 2. Дождитесь синхронизации

IntelliJ IDEA автоматически:
- Скачает Gradle Wrapper (если нужно)
- Загрузит все зависимости
- Настроит проект
- Индексирует код

### 3. Запустите проект

#### Вариант 1: Через IntelliJ IDEA

1. Найдите файл `MagazineApplication.java` в проекте
2. Правой кнопкой мыши → **Run 'MagazineApplication'**

Или используйте кнопку запуска рядом с классом `MagazineApplication`.

#### Вариант 2: Через Gradle задачи

1. Откройте панель **Gradle** (справа в IDEA)
2. Разверните **Tasks → application → bootRun**
3. Двойной клик на `bootRun`

#### Вариант 3: Через командную строку

**Windows (PowerShell):**
```powershell
cd backend
.\gradlew.bat bootRun
```

**Windows (CMD):**
```cmd
cd backend
gradlew.bat bootRun
```

**Linux/Mac:**
```bash
cd backend
./gradlew bootRun
```

## 🔧 Структура проекта

```
backend/
├── build.gradle          # Основной файл конфигурации Gradle
├── settings.gradle       # Настройки проекта
├── gradle.properties     # Свойства Gradle
├── gradlew               # Gradle Wrapper (Windows)
├── gradlew.bat           # Gradle Wrapper (Windows batch)
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
├── src/
│   └── main/
│       ├── java/
│       └── resources/
└── build/                # Папка сборки (создается автоматически)
```

## 📦 Основные Gradle задачи

### Запуск приложения
```bash
./gradlew bootRun
```

### Сборка проекта
```bash
./gradlew build
```

### Очистка проекта
```bash
./gradlew clean
```

### Сборка JAR файла
```bash
./gradlew bootJar
```

JAR файл будет создан в: `build/libs/magazine-backend-1.0.0.jar`

### Запуск тестов
```bash
./gradlew test
```

### Просмотр всех задач
```bash
./gradlew tasks
```

## ⚙️ Настройка IntelliJ IDEA

### Автоматическая настройка

IntelliJ IDEA должна автоматически:
- Распознать проект как Spring Boot
- Настроить Gradle синхронизацию
- Определить главный класс (`MagazineApplication`)

### Ручная настройка (если нужно)

1. **File → Settings → Build, Execution, Deployment → Build Tools → Gradle**
   - **Use Gradle from:** выберите `gradle-wrapper.properties` file
   - **Gradle JVM:** выберите Java 17

2. **File → Project Structure → Project**
   - **SDK:** выберите Java 17
   - **Language level:** 17

3. **File → Project Structure → Modules**
   - Убедитесь, что модуль `magazine-backend` использует Java 17

## 🔍 Проверка установки

### Проверка Gradle версии
```bash
./gradlew --version
```

Должна быть версия 8.5 или выше.

### Проверка Java версии
```bash
java -version
```

Должна быть версия 17 или выше.

### Проверка зависимостей
```bash
./gradlew dependencies
```

## 🐛 Решение проблем

### Проблема: Gradle не найден

**Решение:** Используйте Gradle Wrapper:
- Windows: `gradlew.bat`
- Linux/Mac: `./gradlew`

Wrapper автоматически скачает нужную версию Gradle.

### Проблема: Зависимости не загружаются

**Решение:**
1. Проверьте интернет-соединение
2. Удалите папку `.gradle` в домашней директории
3. Выполните `./gradlew clean build --refresh-dependencies`

### Проблема: IntelliJ IDEA не видит классы

**Решение:**
1. **File → Invalidate Caches / Restart**
2. **Build → Rebuild Project**
3. Проверьте, что Gradle синхронизация завершена

### Проблема: Ошибки компиляции

**Решение:**
1. Убедитесь, что используется Java 17
2. Проверьте `File → Project Structure → Project → SDK`
3. Выполните `./gradlew clean build`

## 📝 Миграция с Maven

Старые файлы Maven (`pom.xml`, `target/`) можно удалить после успешной сборки через Gradle.

Они уже добавлены в `.gitignore` и не будут мешать работе.

## 🎯 Преимущества Gradle

- ✅ Более быстрая сборка
- ✅ Лучшая интеграция с IntelliJ IDEA
- ✅ Гибкая система плагинов
- ✅ Gradle Wrapper - не нужно устанавливать Gradle отдельно
- ✅ Современный синтаксис конфигурации

## 📞 Полезные ссылки

- [Gradle User Guide](https://docs.gradle.org/current/userguide/userguide.html)
- [Spring Boot Gradle Plugin](https://docs.spring.io/spring-boot/docs/current/gradle-plugin/reference/html/)
- [IntelliJ IDEA Gradle Guide](https://www.jetbrains.com/help/idea/gradle.html)
