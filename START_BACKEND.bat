@echo off
echo ========================================
echo   ЗАПУСК БЭКЕНДА С POSTGRESQL
echo ========================================
echo.
echo База данных: PostgreSQL (magazine_db)
echo Порт: 8080
echo.

cd /d "%~dp0"

set JAVA_HOME=C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot
set PATH=%JAVA_HOME%\bin;%USERPROFILE%\maven\apache-maven-3.9.5\bin;%PATH%

echo Проверка Java...
java -version
echo.

echo Запуск Spring Boot...
echo Это может занять 30-60 секунд
echo.

call mvn spring-boot:run

pause
