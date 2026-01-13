# ПРОБЛЕМА С МНОЖЕСТВЕННЫМИ СОЕДИНЕНИЯМИ В PGADMIN

## Проблема
При открытии pgAdmin обнаруживается 100-120 соединений к базе данных, хотя на сервере практически нет активности.

## Возможные причины

### 1. **pgAdmin сам создает много соединений**

pgAdmin может создавать множество соединений по следующим причинам:

#### Автоматическое обновление статистики
- pgAdmin обновляет статистику сервера каждые несколько секунд
- Каждое обновление может создавать новое соединение
- Если открыто несколько панелей (Dashboard, Statistics, Activity), каждая создает свои соединения

#### Множественные окна/вкладки pgAdmin
- Каждое окно pgAdmin создает собственные соединения
- Каждая открытая вкладка Query Tool создает отдельное соединение
- Если открыто несколько окон pgAdmin, соединения умножаются

#### Зомби-соединения (не закрытые)
- Старые соединения могут не закрываться корректно
- Соединения от закрытых окон могут оставаться открытыми

### 2. **Настройки PostgreSQL**

Проверьте максимальное количество соединений:

```sql
-- Проверить текущие настройки
SHOW max_connections;

-- Проверить активные соединения
SELECT count(*), state FROM pg_stat_activity GROUP BY state;

-- Проверить все соединения к вашей БД
SELECT count(*) FROM pg_stat_activity WHERE datname = 'magazine_db';

-- Посмотреть детали соединений
SELECT 
    pid,
    usename,
    application_name,
    client_addr,
    state,
    query_start,
    state_change,
    wait_event_type,
    wait_event
FROM pg_stat_activity 
WHERE datname = 'magazine_db'
ORDER BY query_start;
```

### 3. **Настройки pgAdmin**

#### Отключить автоматическое обновление
1. Откройте pgAdmin
2. File → Preferences → Browser → Display
3. Установите "Auto refresh" в **0** (отключить) или увеличьте интервал
4. Отключите "Refresh rate" для всех панелей

#### Закрыть лишние окна
- Закройте все неиспользуемые окна Query Tool
- Закройте все неиспользуемые вкладки
- Оставьте только необходимые окна открытыми

#### Настройки подключения
1. File → Preferences → Connections
2. Проверьте "Store password"
3. Убедитесь, что не созданы дублирующиеся подключения

### 4. **Решения**

#### Немедленные действия:

1. **Закройте все лишние окна pgAdmin**
   ```sql
   -- Проверить соединения от pgAdmin
   SELECT 
       pid,
       application_name,
       state,
       query
   FROM pg_stat_activity 
   WHERE application_name LIKE '%pgAdmin%'
   ORDER BY query_start;
   ```

2. **Закройте "зомби" соединения** (ОСТОРОЖНО!)
   ```sql
   -- Посмотреть ID процессов
   SELECT pid, application_name, state, query_start
   FROM pg_stat_activity 
   WHERE datname = 'magazine_db' 
     AND state = 'idle'
     AND query_start < NOW() - INTERVAL '5 minutes';
   
   -- Закрыть конкретное соединение (замените PID)
   SELECT pg_terminate_backend(PID);
   
   -- ИЛИ закроет все idle соединения старше 5 минут (ОПАСНО!)
   SELECT pg_terminate_backend(pid)
   FROM pg_stat_activity 
   WHERE datname = 'magazine_db' 
     AND state = 'idle'
     AND query_start < NOW() - INTERVAL '5 minutes';
   ```

3. **Отключите автообновление в pgAdmin**
   - File → Preferences → Browser → Display
   - Auto refresh: **0** (отключить)
   - Dashboard → Auto refresh: **Disabled**

4. **Перезапустите pgAdmin**
   - Полностью закройте pgAdmin
   - Откройте заново
   - Это закроет все старые соединения

#### Настройка PostgreSQL (опционально):

Если проблема повторяется, можно настроить автоматическое закрытие idle соединений:

```sql
-- В postgresql.conf добавить:
idle_in_transaction_session_timeout = 60000  -- 60 секунд (в миллисекундах)

-- Или через SQL (требует перезапуска):
ALTER SYSTEM SET idle_in_transaction_session_timeout = '60s';
SELECT pg_reload_conf();
```

### 5. **Проверка**

После применения решений:

```sql
-- Проверить количество соединений
SELECT count(*) as total_connections
FROM pg_stat_activity 
WHERE datname = 'magazine_db';

-- Должно быть значительно меньше (обычно 5-20 для pgAdmin)
```

### 6. **Рекомендации**

1. **Не оставляйте pgAdmin открытым надолго**
   - Закрывайте когда не используете
   - Особенно Query Tool окна

2. **Используйте один экземпляр pgAdmin**
   - Не открывайте несколько окон одновременно

3. **Отключите автоматическое обновление**
   - Включайте только когда нужно
   - Используйте ручное обновление (F5)

4. **Регулярно перезапускайте pgAdmin**
   - Особенно после длительной работы
   - Это очистит накопленные соединения

## Важно

**100-120 соединений - это НЕ нормально!** 

Обычно pgAdmin должен использовать:
- 1-5 соединений для основного подключения
- 1-2 соединения на каждое окно Query Tool
- Несколько соединений для статистики (если автообновление включено)

Если соединений больше 20-30, это проблема, которую нужно решать.
