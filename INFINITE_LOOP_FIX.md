# ИСПРАВЛЕНИЕ БЕСКОНЕЧНОГО ЦИКЛА ЗАПРОСОВ

## Найденная проблема

В файле `src/pages/ManagerDashboard.tsx` обнаружен **бесконечный цикл**, который вызывал постоянные запросы к базе данных.

### Проблемный код:

```tsx
useEffect(() => {
  if (!isAuthenticated || !isManager) {
    navigate('/login')
    return
  }
  const urlParams = new URLSearchParams(window.location.search)
  const tab = urlParams.get('tab')
  if (tab && ['products', 'users', 'orders', 'delivery', 'statistics', 'transactions'].includes(tab)) {
    setActiveTab(tab as any)  // ← Изменение activeTab
  }
  loadData()  // ← Вызов loadData
}, [isManager, isAuthenticated, navigate, activeTab])  // ← activeTab в зависимостях!

useEffect(() => {
  loadData()  // ← Второй вызов loadData
}, [activeTab])  // ← Тоже реагирует на activeTab
```

### Что происходило:

1. Первый `useEffect` вызывается при изменении `activeTab`
2. Внутри вызывается `setActiveTab()` и `loadData()`
3. `setActiveTab()` изменяет `activeTab`
4. Изменение `activeTab` снова вызывает оба `useEffect`
5. Цикл повторяется бесконечно → **бесконечные запросы к БД!**

### Решение:

1. Убрал `activeTab` из зависимостей первого `useEffect`
2. Первый `useEffect` теперь только устанавливает `activeTab` из URL при первом монтировании
3. Второй `useEffect` отвечает за загрузку данных при изменении `activeTab`
4. Добавил проверку `isAuthenticated && isManager` в `loadData`

### Исправленный код:

```tsx
useEffect(() => {
  if (!isAuthenticated || !isManager) {
    navigate('/login')
    return
  }
  // Проверяем параметр tab из URL только при первом монтировании
  const urlParams = new URLSearchParams(window.location.search)
  const tab = urlParams.get('tab')
  if (tab && ['products', 'users', 'orders', 'delivery', 'statistics', 'transactions'].includes(tab)) {
    setActiveTab(tab as any)
  }
}, [isManager, isAuthenticated, navigate])  // ← activeTab убран из зависимостей

useEffect(() => {
  if (isAuthenticated && isManager) {
    loadData()
  }
}, [activeTab, isAuthenticated, isManager])  // ← Единственный useEffect для загрузки данных
```

## Результат

После исправления:
- ✅ Запросы к БД выполняются только при изменении вкладки
- ✅ Нет бесконечного цикла
- ✅ Устранена утечка запросов к PostgreSQL

## Дополнительно

Также были оптимизированы:
- Пул соединений БД (см. CONNECTION_POOL_FIX.md)
- N+1 проблемы с запросами (см. DATABASE_PERFORMANCE_ISSUES.md)
