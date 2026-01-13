# Скрипт для запуска Spring Boot бэкенда
Write-Host "Запуск Spring Boot бэкенда..." -ForegroundColor Green

# Устанавливаем JAVA_HOME на Java 17
$javaHome = "C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot"
if (Test-Path $javaHome) {
    $env:JAVA_HOME = $javaHome
    Write-Host "JAVA_HOME установлен на Java 17" -ForegroundColor Cyan
} else {
    Write-Host "Предупреждение: Java 17 не найдена по пути $javaHome" -ForegroundColor Yellow
}

# Добавляем Java и Maven в PATH
$mavenPath = "$env:USERPROFILE\maven\apache-maven-3.9.5\bin"
$env:Path = "$env:JAVA_HOME\bin;$mavenPath;$env:Path"
Write-Host "Java и Maven добавлены в PATH" -ForegroundColor Cyan

# Проверяем Maven
Write-Host "`nПроверка Maven..." -ForegroundColor Yellow
mvn --version

# Переходим в директорию backend
Set-Location $PSScriptRoot

Write-Host "`nЗапуск Spring Boot приложения..." -ForegroundColor Yellow
Write-Host "Это может занять 30-60 секунд при первой компиляции" -ForegroundColor Cyan
Write-Host "Бэкенд будет доступен на: http://localhost:8080" -ForegroundColor Green

# Запускаем Spring Boot
mvn spring-boot:run
