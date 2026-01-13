# Тест подключения к PostgreSQL
$env:PGPASSWORD='221387'
$connectionString = "postgresql://postgres:221387@localhost:5432/magazine_db"

Write-Host "Проверка подключения к PostgreSQL..." -ForegroundColor Cyan
Write-Host "База данных: magazine_db" -ForegroundColor Yellow
Write-Host "Пользователь: postgres" -ForegroundColor Yellow
Write-Host "Хост: localhost:5432" -ForegroundColor Yellow

# Проверяем, доступен ли PostgreSQL
$pgPort = Get-NetTCPConnection -LocalPort 5432 -ErrorAction SilentlyContinue
if ($pgPort) {
    Write-Host "✓ PostgreSQL слушает на порту 5432" -ForegroundColor Green
} else {
    Write-Host "✗ PostgreSQL не слушает на порту 5432" -ForegroundColor Red
    exit 1
}

Write-Host "`nКонфигурация application.properties:" -ForegroundColor Cyan
Write-Host "spring.datasource.url=jdbc:postgresql://localhost:5432/magazine_db" -ForegroundColor Yellow
Write-Host "spring.datasource.username=postgres" -ForegroundColor Yellow
Write-Host "spring.datasource.password=221387" -ForegroundColor Yellow

Write-Host "`nТеперь запустите бэкенд через: .\start-backend.ps1" -ForegroundColor Green
