@echo off
chcp 65001 >nul
title CRYVISUAL 1.0.0 — Сборка JAR (Minecraft 1.21.11)
echo [1/3] Проверка Java 21...
java -version || (echo Установите JDK 21 Temurin и повторите попытку! & pause & exit /b 1)
if not exist "gradlew.bat" (
    echo [2/3] Генерация Gradle Wrapper...
    where gradle >nul 2>nul && gradle wrapper --gradle-version 8.12 || (
        echo Gradle не найден. Используйте GitHub Actions workflow (.github/workflows/build.yml) для сборки без установки Gradle!
        pause & exit /b 1
    )
)
echo [3/3] Запуск сборки cryvisual-1.0.0.jar...
call gradlew.bat build --no-daemon
echo.
echo ГОТОВО! Проверьте папку build\libs\cryvisual-1.0.0.jar
pause