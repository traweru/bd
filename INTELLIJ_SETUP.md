# 🎯 Настройка проекта в IntelliJ IDEA

## 📋 Пошаговая инструкция

### Шаг 1: Откройте проект

1. Запустите **IntelliJ IDEA**
2. Нажмите **File → Open** (или **Open or Import**)
3. Выберите папку `backend` (не корневую папку проекта!)
4. Нажмите **OK**

### Шаг 2: Выберите тип проекта

IntelliJ IDEA спросит, как открыть проект:

1. Выберите **Open as Gradle Project**
2. Нажмите **OK**

Если IDEA не предложил выбор, он автоматически определит проект как Gradle.

### Шаг 3: Дождитесь синхронизации

IntelliJ IDEA автоматически:
- ✅ Распознает Gradle проект
- ✅ Создаст Gradle Wrapper (если нужно)
- ✅ Загрузит все зависимости
- ✅ Настроит структуру проекта
- ✅ Проиндексирует код

**Это может занять несколько минут при первом запуске.**

### Шаг 4: Настройте JDK (если нужно)

1. **File → Project Structure** (или `Ctrl+Alt+Shift+S`)
2. Выберите **Project**
3. В поле **SDK** выберите **JDK 17** (или создайте новый)
4. В поле **Language level** выберите **17**
5. Нажмите **OK**

### Шаг 5: Запустите проект

#### Способ 1: Через главный класс (рекомендуется)

1. Найдите файл `MagazineApplication.java` в проекте
   - Путь: `src/main/java/com/magazine/MagazineApplication.java`
2. Правой кнопкой мыши на класс `MagazineApplication`
3. Выберите **Run 'MagazineApplication'**

Или просто нажмите зеленую стрелку ▶ рядом с классом.

#### Способ 2: Через панель Gradle

1. Откройте панель **Gradle** (справа в окне IDEA)
   - Если панели нет: **View → Tool Windows → Gradle**
2. Разверните **magazine-backend → Tasks → application**
3. Двойной клик на **bootRun**

#### Способ 3: Создать конфигурацию запуска

1. **Run → Edit Configurations**
2. Нажмите **+** → **Spring Boot**
3. Укажите:
   - **Name:** MagazineApplication
   - **Main class:** `com.magazine.MagazineApplication`
   - **Module:** magazine-backend.main
4. Нажмите **OK**
5. Запустите через меню **Run** или зеленую стрелку

## ✅ Проверка успешной настройки

### 1. Структура проекта

В левой панели должна быть видна структура:
```
magazine-backend
├── .gradle
├── .idea
├── build
├── gradle
│   └── wrapper
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── magazine
│   │   └── resources
│   └── test
├── build.gradle
├── settings.gradle
└── gradlew.bat
```

### 2. Панель Gradle

Панель Gradle должна показывать:
- ✅ Проект `magazine-backend`
- ✅ Задачи (Tasks)
- ✅ Зависимости (Dependencies)

### 3. Компиляция

1. **Build → Rebuild Project**
2. Проверьте, что нет ошибок компиляции
3. Внизу должна появиться надпись: **Build completed successfully**

## 🔧 Настройка Gradle в IDEA

### Если нужно изменить настройки Gradle:

1. **File → Settings** (или `Ctrl+Alt+S`)
2. Перейдите в **Build, Execution, Deployment → Build Tools → Gradle**
3. Настройки:
   - **Use Gradle from:** выберите `gradle-wrapper.properties` file
   - **Gradle JVM:** выберите Java 17
   - **Run tests using:** IntelliJ IDEA (или Gradle)

## 🐛 Решение проблем

### Проблема: "Gradle project sync failed"

**Решение:**
1. **File → Invalidate Caches / Restart**
2. Выберите **Invalidate and Restart**
3. После перезапуска: **File → Sync Project with Gradle Files**

### Проблема: "SDK is not specified"

**Решение:**
1. **File → Project Structure → Project**
2. Выберите **SDK:** Java 17
3. Если нет Java 17, нажмите **New...** и укажите путь к JDK 17

### Проблема: "Cannot resolve symbol"

**Решение:**
1. **File → Invalidate Caches / Restart**
2. **Build → Rebuild Project**
3. Убедитесь, что Gradle синхронизация завершена (смотрите внизу справа)

### Проблема: Класс MagazineApplication не запускается

**Решение:**
1. Проверьте, что главный класс правильный: `com.magazine.MagazineApplication`
2. **Run → Edit Configurations**
3. Проверьте, что указан правильный модуль
4. **Build → Rebuild Project**

### Проблема: Зависимости не загружаются

**Решение:**
1. Проверьте интернет-соединение
2. В панели Gradle нажмите кнопку обновления (🔄)
3. Или: **File → Sync Project with Gradle Files**
4. Или в терминале: `./gradlew build --refresh-dependencies`

## 📝 Полезные горячие клавиши

- `Ctrl+Shift+F10` - Запустить текущий класс
- `Shift+F10` - Запустить последнюю конфигурацию
- `Ctrl+F9` - Собрать проект
- `Ctrl+Shift+A` - Найти действие (Action)
- `Alt+F12` - Открыть терминал

## 🎓 Дополнительные настройки

### Автоматический импорт

IDEA автоматически предлагает импортировать изменения из `build.gradle`. 
Можно включить автоматический импорт:
- Всплывающее окно при изменении `build.gradle` → **Enable Auto-Import**

### Код-форматирование

1. **File → Settings → Editor → Code Style → Java**
2. Выберите стиль кода (например, Google или Oracle)
3. Нажмите **Apply**

### Плагины для разработки

Рекомендуемые плагины:
- **Lombok Plugin** - для работы с Lombok (должен быть включен по умолчанию)
- **Spring Boot** - для Spring Boot проектов

## ✅ Готово!

После выполнения всех шагов вы сможете:
- ✅ Открывать и редактировать код
- ✅ Запускать приложение прямо из IDEA
- ✅ Использовать все функции IDEA (автодополнение, отладка и т.д.)
- ✅ Собирать проект через Gradle

Проект готов к разработке! 🚀
