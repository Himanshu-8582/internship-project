\
@echo off
REM Run script for Windows.
if not exist lib\mysql-connector-java.jar (
  echo Please put mysql-connector-java.jar into lib\ folder.
  pause
)
java -cp "bin;lib/mysql-connector-java.jar" Main
