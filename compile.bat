\
@echo off
REM Compile script for Windows. Place mysql-connector-java.jar inside lib\ then run.
if not exist lib\mysql-connector-java.jar (
  echo Please put mysql-connector-java.jar into lib\ folder and press any key...
  pause
)
mkdir bin 2>nul
javac -cp "lib/mysql-connector-java.jar;src" -d bin src\Main.java src\db\DBConnection.java src\ui\*.java src\models\*.java src\util\*.java
echo Compile finished.
pause
