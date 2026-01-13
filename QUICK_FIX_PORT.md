# ⚡ Быстрое решение проблемы с портом 8080

## 🔴 Проблема
```
Web server failed to start. Port 8080 was already in use.
```

## ✅ Решение (выберите одно)

### Вариант 1: Автоматически (рекомендуется)
```powershell
cd backend
.\kill-port-8080.ps1
```

### Вариант 2: Вручную через командную строку
```cmd
netstat -ano | findstr :8080
taskkill /F /PID <найденный_PID>
```

Например, если найден PID 20772:
```cmd
taskkill /F /PID 20772
```

### Вариант 3: Использовать другой порт

Измените в `application.properties`:
```properties
server.port=8081
```

И обновите фронтенд, чтобы использовать новый порт.

## 🚀 После освобождения порта

Запустите приложение снова в IntelliJ IDEA:
- Найдите `MagazineApplication.java`
- Правой кнопкой → **Run 'MagazineApplication'**

Или через командную строку:
```bash
.\gradlew.bat bootRun
```

## 📖 Подробная инструкция

См. `FIX_PORT_8080.md` для полной документации.
