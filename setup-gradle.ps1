# Скрипт для настройки Gradle Wrapper
Write-Host "Настройка Gradle Wrapper..." -ForegroundColor Cyan

# Проверяем наличие Gradle
$gradleInstalled = Get-Command gradle -ErrorAction SilentlyContinue

if ($gradleInstalled) {
    Write-Host "Gradle найден, создаем wrapper..." -ForegroundColor Green
    gradle wrapper --gradle-version 8.5
    Write-Host "Gradle Wrapper успешно создан!" -ForegroundColor Green
} else {
    Write-Host "Gradle не установлен. Создаем структуру для ручной настройки..." -ForegroundColor Yellow
    
    # Создаем структуру папок
    New-Item -ItemType Directory -Force -Path "gradle\wrapper" | Out-Null
    
    Write-Host ""
    Write-Host "Для создания Gradle Wrapper выполните одно из следующих действий:" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "1. Установите Gradle и выполните: gradle wrapper --gradle-version 8.5" -ForegroundColor White
    Write-Host "2. Используйте IntelliJ IDEA - он создаст wrapper автоматически при открытии проекта" -ForegroundColor White
    Write-Host "3. Или скачайте готовые wrapper файлы с:" -ForegroundColor White
    Write-Host "   https://raw.githubusercontent.com/gradle/gradle/v8.5.0/gradle/wrapper/gradle-wrapper.jar" -ForegroundColor Gray
    Write-Host ""
    Write-Host "Файл gradle-wrapper.properties уже создан в gradle/wrapper/" -ForegroundColor Green
}

Write-Host ""
Write-Host "Следующие шаги:" -ForegroundColor Cyan
Write-Host "1. Откройте проект в IntelliJ IDEA" -ForegroundColor White
Write-Host "2. IDEA автоматически определит Gradle проект и создаст wrapper если нужно" -ForegroundColor White
Write-Host "3. Дождитесь синхронизации проекта" -ForegroundColor White
Write-Host "4. Запустите MagazineApplication" -ForegroundColor White
