# Скрипт для установки Maven
Write-Host "Установка Apache Maven..." -ForegroundColor Green

$mavenVersion = "3.9.6"
$mavenUrl = "https://dlcdn.apache.org/maven/maven-3/$mavenVersion/binaries/apache-maven-$mavenVersion-bin.zip"
$downloadPath = "$env:TEMP\maven.zip"
$installPath = "C:\Program Files\Apache\maven"

# Создаем директорию для Maven
if (-not (Test-Path $installPath)) {
    New-Item -ItemType Directory -Path $installPath -Force | Out-Null
}

Write-Host "Скачивание Maven $mavenVersion..." -ForegroundColor Yellow
try {
    Invoke-WebRequest -Uri $mavenUrl -OutFile $downloadPath
    Write-Host "✓ Maven скачан" -ForegroundColor Green
} catch {
    Write-Host "✗ Ошибка скачивания: $_" -ForegroundColor Red
    exit 1
}

Write-Host "Распаковка Maven..." -ForegroundColor Yellow
try {
    Expand-Archive -Path $downloadPath -DestinationPath $installPath -Force
    $mavenHome = Get-ChildItem -Path $installPath -Directory | Where-Object { $_.Name -like "apache-maven-*" } | Select-Object -First 1
    
    if ($mavenHome) {
        $mavenBin = Join-Path $mavenHome.FullName "bin"
        Write-Host "✓ Maven распакован в: $($mavenHome.FullName)" -ForegroundColor Green
        
        # Добавляем в PATH (требует прав администратора)
        $currentPath = [Environment]::GetEnvironmentVariable("Path", "User")
        if ($currentPath -notlike "*$mavenBin*") {
            [Environment]::SetEnvironmentVariable("Path", "$currentPath;$mavenBin", "User")
            Write-Host "✓ Maven добавлен в PATH" -ForegroundColor Green
            Write-Host "`nВАЖНО: Перезапустите терминал или выполните:" -ForegroundColor Yellow
            Write-Host "`$env:Path = [System.Environment]::GetEnvironmentVariable('Path','User')" -ForegroundColor Cyan
        }
        
        Write-Host "`nMaven установлен успешно!" -ForegroundColor Green
        Write-Host "Проверка: mvn --version" -ForegroundColor Cyan
    }
} catch {
    Write-Host "✗ Ошибка распаковки: $_" -ForegroundColor Red
    exit 1
} finally {
    # Удаляем временный файл
    if (Test-Path $downloadPath) {
        Remove-Item $downloadPath -Force
    }
}
