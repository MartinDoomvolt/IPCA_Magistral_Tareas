@echo off
echo Compilando ejercicios de Java...
javac *.java
if %errorlevel% equ 0 (
    echo Compilacion exitosa. Iniciando programa...
    echo.
    java Main
) else (
    echo Error durante la compilacion. Por favor verifica que Java JDK este instalado.
)
pause
