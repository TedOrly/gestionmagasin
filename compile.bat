@echo off
echo Compilation de l'application Gestion Magasin...
javac -cp "lib\mysql-connector-j-8.3.0.jar" -d bin src\utils\*.java src\view\*.java
if %errorlevel% == 0 (
    echo Compilation reussie!
) else (
    echo Erreur lors de la compilation
)
pause