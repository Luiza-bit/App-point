@echo off
cd /d "%~dp0.."
echo Gerando Gradle Wrapper 9.3.1...
gradle wrapper --gradle-version 9.3.1
pause
