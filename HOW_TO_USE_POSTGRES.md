# Как переключиться на PostgreSQL (когда будет готово)

## Текущая конфигурация: H2 (in-memory)

Сейчас используется H2 база данных, которая:
- ✅ Работает сразу без настройки
- ✅ Создается автоматически при запуске
- ✅ Доступна через браузер на http://localhost:8080/h2-console

## Переключение на PostgreSQL (когда будет настроен):

### 1. Убедитесь, что PostgreSQL запущен
```powershell
# Проверьте, что сервис запущен
Get-Service postgresql*
```

### 2. Создайте базу данных через pgAdmin:
- Откройте pgAdmin
- Подключитесь к серверу
- Создайте базу данных `magazine_db`

### 3. Измените application.properties:

Закомментируйте H2:
```properties
# spring.datasource.url=jdbc:h2:mem:magazinedb
# spring.datasource.driverClassName=org.h2.Driver
# spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

Раскомментируйте PostgreSQL:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/magazine_db
spring.datasource.username=postgres
spring.datasource.password=ваш_пароль
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

### 4. Перезапустите бэкенд

## Просмотр данных сейчас (H2):

1. Запустите бэкенд
2. Откройте в браузере: http://localhost:8080/h2-console
3. Подключитесь:
   - JDBC URL: `jdbc:h2:mem:magazinedb`
   - Username: `sa`
   - Password: (пусто)
4. Нажмите "Connect"
5. Выполните запрос: `SELECT * FROM products;`
