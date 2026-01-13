# 🎯 Быстрый старт с Gradle

## 📦 Что нужно перед запуском

1. **Java 17** (JDK 17) - должна быть установлена
2. **IntelliJ IDEA** (любая версия, включая Community Edition)

## 🚀 Запуск проекта

### Вариант 1: Через IntelliJ IDEA (рекомендуется)

1. Откройте IntelliJ IDEA
2. **File → Open** → выберите папку `backend`
3. IDEA автоматически определит Gradle проект
4. Дождитесь синхронизации (идет автоматически)
5. Найдите `MagazineApplication.java`
6. Правой кнопкой → **Run 'MagazineApplication'**

**Готово!** Сервер запустится на `http://localhost:8080`

### Вариант 2: Через командную строку

**Windows:**
```cmd
cd backend
gradlew.bat bootRun
```

**Linux/Mac:**
```bash
cd backend
./gradlew bootRun
```

> Примечание: При первом запуске Gradle Wrapper автоматически скачает Gradle 8.5

## 📁 Структура проекта

```
backend/
├── build.gradle              ← Основной файл конфигурации
├── settings.gradle           ← Настройки проекта
├── gradle.properties         ← Свойства Gradle
├── gradlew                   ← Gradle Wrapper (Unix)
├── gradlew.bat               ← Gradle Wrapper (Windows)
├── gradle/
│   └── wrapper/              ← Gradle Wrapper файлы
├── src/
│   ├── main/
│   │   ├── java/             ← Исходный код Java
│   │   └── resources/        ← Ресурсы (application.properties и т.д.)
│   └── test/                 ← Тесты
└── build/                    ← Папка сборки (создается автоматически)
```

## 🔍 Проверка установки

### Проверить Java
```bash
java -version
```
Должна быть версия 17 или выше.

### Проверить Gradle (после первого запуска)
```bash
# Windows
gradlew.bat --version

# Linux/Mac
./gradlew --version
```

## 📚 Дополнительная документация

- **Подробная настройка IDEA:** `INTELLIJ_SETUP.md`
- **Руководство по Gradle:** `GRADLE_SETUP.md`
- **Руководство по изображениям:** `IMAGES_GUIDE.md`

## ❓ Частые вопросы

**Q: Нужно ли устанавливать Gradle отдельно?**  
A: Нет, используется Gradle Wrapper - он скачается автоматически.

**Q: Что делать, если IDEA не видит проект?**  
A: См. `INTELLIJ_SETUP.md` раздел "Решение проблем".

**Q: Можно ли использовать Maven вместо Gradle?**  
A: Проект переведен на Gradle. Старые Maven файлы можно удалить.

**Q: Как собрать JAR файл?**  
A: `./gradlew bootJar` или через IDEA: Gradle → Tasks → build → bootJar

## ✅ После успешного запуска

- Сервер будет доступен на: `http://localhost:8080`
- API документация: `http://localhost:8080/api/products`
- Проверьте логи в консоли IDEA или терминале

Удачи! 🎉
