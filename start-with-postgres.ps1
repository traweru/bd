# Скрипт для запуска бэкенда с PostgreSQL
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  ЗАПУСК БЭКЕНДА С POSTGRESQL" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Устанавливаем Java и Maven
$env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot"
$mavenPath = "$env:USERPROFILE\maven\apache-maven-3.9.5\bin"
$env:Path = "$env:JAVA_HOME\bin;$mavenPath;$env:Path"

Write-Host "Конфигурация:" -ForegroundColor Yellow
Write-Host "  База данных: PostgreSQL (magazine_db)" -ForegroundColor White
Write-Host "  Порт: 8080" -ForegroundColor White
Write-Host "  Пользователь: postgres" -ForegroundColor White
Write-Host ""

# Проверяем PostgreSQL
Write-Host "Проверка PostgreSQL..." -ForegroundColor Yellow
$pgCheck = Get-NetTCPConnection -LocalPort 5432 -ErrorAction SilentlyContinue
if ($pgCheck) {
    Write-Host "  PostgreSQL работает" -ForegroundColor Green
} else {
    Write-Host "  ОШИБКА: PostgreSQL не запущен!" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "Запуск Spring Boot..." -ForegroundColor Yellow
Write-Host "Это может занять 30-60 секунд" -ForegroundColor Cyan
Write-Host ""

cd $PSScriptRoot
mvn spring-boot:run
