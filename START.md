# Инструкция по запуску бэкенда

## Требования

1. **Java 17 или выше** (текущая версия: Java 8 - нужно обновить!)
2. **Maven 3.6+**

## Установка зависимостей

### Установка Java 17+
Скачайте и установите Java 17+ с [Oracle](https://www.oracle.com/java/technologies/downloads/) или [OpenJDK](https://adoptium.net/)

### Установка Maven
1. Скачайте Maven с [Apache Maven](https://maven.apache.org/download.cgi)
2. Распакуйте архив
3. Добавьте Maven в PATH:
   - Добавьте переменную окружения `MAVEN_HOME` = путь к папке Maven
   - Добавьте `%MAVEN_HOME%\bin` в PATH

Или используйте Chocolatey (если установлен):
```powershell
choco install maven
```

## Запуск проекта

### Вариант 1: Через Maven
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### Вариант 2: Через IDE
1. Откройте проект в IntelliJ IDEA или Eclipse
2. Найдите класс `MagazineApplication.java`
3. Запустите его как Java Application

### Вариант 3: Скомпилированный JAR
```bash
cd backend
mvn clean package
java -jar target/magazine-backend-1.0.0.jar
```

## Проверка работы

После запуска бэкенд будет доступен на: `http://localhost:8080`

Проверьте работу API:
```powershell
# Получить все продукты
curl http://localhost:8080/api/products

# Или используйте тестовый скрипт
..\test-api.ps1
```

## H2 Console

Для просмотра базы данных:
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:magazinedb`
- Username: `sa`
- Password: (пусто)
