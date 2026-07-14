@echo off
cd /d "%~dp0.."
echo Limpando builds locais do projeto...
if exist build rmdir /s /q build
if exist app\build rmdir /s /q app\build
if exist .gradle rmdir /s /q .gradle
echo Limpeza finalizada. Agora abra o Android Studio e sincronize novamente.
pause
