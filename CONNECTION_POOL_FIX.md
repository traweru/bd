# ИСПРАВЛЕНИЕ ПРОБЛЕМЫ МНОЖЕСТВЕННЫХ СОЕДИНЕНИЙ К БД

## Проблема
При запуске приложения создается множество соединений к PostgreSQL, что перегружает базу данных.

## Внесенные изменения

### 1. Оптимизация пула соединений (application.properties)

**Было:**
```properties
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.connection-timeout=30000
```

**Стало:**
```properties
spring.datasource.hikari.maximum-pool-size=5
spring.datasource.hikari.minimum-idle=2
spring.datasource.hikari.connection-timeout=20000
spring.datasource.hikari.idle-timeout=300000
spring.datasource.hikari.max-lifetime=600000
spring.datasource.hikari.leak-detection-threshold=60000
spring.datasource.hikari.connection-test-query=SELECT 1
spring.datasource.hikari.auto-commit=false
```

**Изменения:**
- `maximum-pool-size`: уменьшено с 10 до 5 (меньше одновременных соединений)
- `minimum-idle`: уменьшено с 5 до 2 (меньше соединений в простое)
- `idle-timeout`: 300 секунд - соединения бездействующие более 5 минут закрываются
- `max-lifetime`: 600 секунд - максимальное время жизни соединения 10 минут
- `leak-detection-threshold`: 60 секунд - обнаружение утечек соединений
- `connection-test-query`: проверка соединения перед использованием
- `auto-commit=false`: более эффективное управление транзакциями

### 2. Отключение лишнего логирования SQL

**Было:**
```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
logging.level.com.magazine=DEBUG
logging.level.org.springframework.security=DEBUG
```

**Стало:**
```properties
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=false
logging.level.com.magazine=INFO
logging.level.org.springframework.security=INFO
logging.level.org.hibernate.SQL=WARN
logging.level.org.hibernate.type.descriptor.sql.BasicBinder=WARN
logging.level.com.zaxxer.hikari=WARN
```

**Зачем:** Логирование SQL запросов создает дополнительную нагрузку на систему.

### 3. Оптимизация Hibernate

**Добавлено:**
```properties
spring.jpa.properties.hibernate.connection.provider_disables_autocommit=true
```

**Зачем:** Отключает авто-коммит для более эффективного управления транзакциями.

## Ожидаемый результат

1. **Меньше соединений:** Максимум 5 соединений вместо 10
2. **Быстрее освобождаются:** Соединения закрываются через 5 минут простоя
3. **Обнаружение утечек:** Система автоматически обнаружит, если соединения не закрываются
4. **Меньше нагрузки:** Отключено лишнее логирование

## Дополнительные рекомендации

### Если проблема сохраняется:

1. **Проверьте фронтенд:** Убедитесь, что фронтенд не делает слишком много запросов
   - Проверьте Network tab в браузере
   - Убедитесь, что нет бесконечных циклов запросов
   - Проверьте интервалы опроса (polling)

2. **Мониторинг соединений:**
   ```sql
   -- В PostgreSQL проверить активные соединения
   SELECT count(*), state FROM pg_stat_activity GROUP BY state;
   
   -- Проверить соединения к конкретной БД
   SELECT count(*) FROM pg_stat_activity WHERE datname = 'magazine_db';
   ```

3. **Если нужно увеличить пул** (не рекомендуется, лучше найти причину):
   ```properties
   spring.datasource.hikari.maximum-pool-size=10
   spring.datasource.hikari.minimum-idle=3
   ```

4. **Проверьте, нет ли множественных экземпляров приложения:**
   - Убедитесь, что запущен только один экземпляр
   - Проверьте процессы: `netstat -ano | findstr :8080` (Windows)

## Мониторинг

После применения изменений отслеживайте:
- Количество активных соединений в PostgreSQL
- Логи приложения на наличие предупреждений об утечках соединений
- Производительность приложения
