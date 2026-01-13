# Полный скрипт для запуска бэкенда с правильными настройками Java
Write-Host "=== Запуск Spring Boot бэкенда ===" -ForegroundColor Green

# Устанавливаем JAVA_HOME
$javaHome = "C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot"
if (-not (Test-Path $javaHome)) {
    Write-Host "ОШИБКА: Java 17 не найдена по пути: $javaHome" -ForegroundColor Red
    exit 1
}

$env:JAVA_HOME = $javaHome
Write-Host "JAVA_HOME: $env:JAVA_HOME" -ForegroundColor Cyan

# Настраиваем PATH
$mavenPath = "$env:USERPROFILE\maven\apache-maven-3.9.5\bin"
$env:Path = "$env:JAVA_HOME\bin;$mavenPath;$env:Path"

# Проверяем версии
Write-Host "`nПроверка Java:" -ForegroundColor Yellow
java -version

Write-Host "`nПроверка Maven:" -ForegroundColor Yellow
mvn -version

# Переходим в директорию backend
Set-Location $PSScriptRoot

Write-Host "`n=== Запуск Spring Boot ===" -ForegroundColor Green
Write-Host "Бэкенд будет доступен на: http://localhost:8080" -ForegroundColor Cyan
Write-Host "Первая компиляция может занять 1-2 минуты..." -ForegroundColor Yellow

# Запускаем
mvn spring-boot:run
