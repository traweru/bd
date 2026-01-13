# Скрипт для остановки процесса на порту 8080
Write-Host "Поиск процесса на порту 8080..." -ForegroundColor Cyan

$port = 8080
$processes = netstat -ano | findstr ":$port.*LISTENING"

if ($processes) {
    $pid = ($processes | ForEach-Object { ($_ -split '\s+')[-1] } | Select-Object -Unique)
    
    if ($pid) {
        Write-Host "Найден процесс с PID: $pid" -ForegroundColor Yellow
        
        try {
            $process = Get-Process -Id $pid -ErrorAction Stop
            Write-Host "Процесс: $($process.ProcessName) (PID: $pid)" -ForegroundColor White
            Write-Host "Останавливаю процесс..." -ForegroundColor Yellow
            
            Stop-Process -Id $pid -Force
            Start-Sleep -Seconds 2
            
            # Проверяем, что порт освобожден
            $check = netstat -ano | findstr ":$port.*LISTENING"
            if (-not $check) {
                Write-Host "✓ Порт $port успешно освобожден!" -ForegroundColor Green
            } else {
                Write-Host "⚠ Процесс остановлен, но порт может быть еще занят. Подождите несколько секунд." -ForegroundColor Yellow
            }
        } catch {
            Write-Host "Ошибка при остановке процесса: $_" -ForegroundColor Red
            Write-Host "Попробуйте остановить процесс вручную:" -ForegroundColor Yellow
            Write-Host "taskkill /F /PID $pid" -ForegroundColor White
        }
    } else {
        Write-Host "Не удалось определить PID процесса" -ForegroundColor Red
    }
} else {
    Write-Host "✓ Порт $port свободен!" -ForegroundColor Green
}

Write-Host ""
Write-Host "Теперь вы можете запустить приложение:" -ForegroundColor Cyan
Write-Host "  В IntelliJ IDEA: Run 'MagazineApplication'" -ForegroundColor White
Write-Host "  Или: .\gradlew.bat bootRun" -ForegroundColor White
