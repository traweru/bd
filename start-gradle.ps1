# Скрипт для запуска проекта через Gradle
Write-Host "Запуск Spring Boot приложения через Gradle..." -ForegroundColor Cyan

# Проверяем наличие gradlew
if (Test-Path "gradlew.bat") {
    Write-Host "Используем Gradle Wrapper..." -ForegroundColor Green
    .\gradlew.bat bootRun
} else {
    Write-Host "Gradle Wrapper не найден!" -ForegroundColor Red
    Write-Host ""
    Write-Host "Выполните одно из следующих действий:" -ForegroundColor Yellow
    Write-Host "1. Откройте проект в IntelliJ IDEA - он создаст wrapper автоматически" -ForegroundColor White
    Write-Host "2. Или выполните: .\setup-gradle.ps1" -ForegroundColor White
    Write-Host "3. Или установите Gradle и выполните: gradle wrapper" -ForegroundColor White
}
