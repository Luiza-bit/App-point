@echo off
cd /d "%~dp0.."
if exist gradlew.bat (
    call gradlew.bat clean assembleDebug --stacktrace
) else (
    echo gradlew.bat nao encontrado. Rode primeiro scripts\01_gerar_wrapper_gradle_9_3_1.bat ou gere pelo Android Studio.
)
pause
