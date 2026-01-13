# Скрипт для настройки PostgreSQL базы данных
Write-Host "=== Настройка PostgreSQL для Magazine ===" -ForegroundColor Green

# Проверяем, установлен ли PostgreSQL
$psqlPath = Get-Command psql -ErrorAction SilentlyContinue

if (-not $psqlPath) {
    Write-Host "PostgreSQL не найден в PATH." -ForegroundColor Yellow
    Write-Host "Варианты установки:" -ForegroundColor Cyan
    Write-Host "1. Через winget: winget install PostgreSQL.PostgreSQL" -ForegroundColor White
    Write-Host "2. Скачайте с https://www.postgresql.org/download/windows/" -ForegroundColor White
    Write-Host ""
    Write-Host "После установки добавьте PostgreSQL в PATH или используйте полный путь к psql.exe" -ForegroundColor Yellow
    exit 1
}

Write-Host "PostgreSQL найден: $($psqlPath.Source)" -ForegroundColor Green

# Запрашиваем данные для подключения
Write-Host "`nВведите данные для подключения к PostgreSQL:" -ForegroundColor Yellow
$dbUser = Read-Host "Имя пользователя (по умолчанию: postgres)"
if ([string]::IsNullOrWhiteSpace($dbUser)) {
    $dbUser = "postgres"
}

$dbPassword = Read-Host "Пароль" -AsSecureString
$dbPasswordPlain = [Runtime.InteropServices.Marshal]::PtrToStringAuto(
    [Runtime.InteropServices.Marshal]::SecureStringToBSTR($dbPassword)
)

# Устанавливаем переменную окружения для пароля
$env:PGPASSWORD = $dbPasswordPlain

Write-Host "`nСоздание базы данных magazine_db..." -ForegroundColor Yellow

# Создаем базу данных
$createDbQuery = "CREATE DATABASE magazine_db;"

try {
    $result = & psql -U $dbUser -d postgres -c $createDbQuery 2>&1
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ База данных создана успешно!" -ForegroundColor Green
    } elseif ($result -match "already exists") {
        Write-Host "✓ База данных уже существует" -ForegroundColor Cyan
    } else {
        Write-Host "✗ Ошибка при создании базы данных:" -ForegroundColor Red
        Write-Host $result -ForegroundColor Red
        exit 1
    }
} catch {
    Write-Host "✗ Ошибка: $_" -ForegroundColor Red
    exit 1
} finally {
    # Удаляем пароль из переменной окружения
    Remove-Item Env:\PGPASSWORD -ErrorAction SilentlyContinue
}

Write-Host "`n=== Настройка завершена ===" -ForegroundColor Green
Write-Host "Обновите application.properties с правильными данными:" -ForegroundColor Cyan
Write-Host "spring.datasource.username=$dbUser" -ForegroundColor White
Write-Host "spring.datasource.password=ваш_пароль" -ForegroundColor White
