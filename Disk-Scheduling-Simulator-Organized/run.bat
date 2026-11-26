@echo off
if not exist out mkdir out
javac -d out src\DiskSchedulingSimulator.java
if errorlevel 1 pause & exit /b 1
java -cp out DiskSchedulingSimulator
pause
