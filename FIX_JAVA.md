# 🔧 Исправление проблемы с Java

## Проблема:
```
class file version 61.0, this version of the Java Runtime only recognizes class file versions up to 52.0
```

Это означает, что Maven использует Java 8 вместо Java 17.

## ✅ Решение:

### Вариант 1: Установить JAVA_HOME в текущей сессии
```powershell
$env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
```

### Вариант 2: Использовать скрипт запуска
```powershell
cd backend
.\start-backend.ps1
```

### Вариант 3: Установить JAVA_HOME постоянно

1. Откройте "Переменные среды":
   - Нажмите Win + R
   - Введите `sysdm.cpl` и нажмите Enter
   - Перейдите на вкладку "Дополнительно"
   - Нажмите "Переменные среды"

2. Создайте новую системную переменную:
   - Имя: `JAVA_HOME`
   - Значение: `C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot`

3. Обновите переменную PATH:
   - Добавьте в начало: `%JAVA_HOME%\bin`

4. Перезапустите терминал

## Проверка:

После настройки проверьте:
```powershell
java -version
# Должно показать: openjdk version "17.0.17"

mvn -version
# Должно показать: Java version: 17.0.17
```

## Запуск бэкенда:

```powershell
cd backend
$env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot"
$env:Path = "$env:JAVA_HOME\bin;$env:USERPROFILE\maven\apache-maven-3.9.5\bin;$env:Path"
mvn spring-boot:run
```
