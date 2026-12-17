@echo off
setlocal

if exist out\test rmdir /s /q out\test
mkdir out\test

javac -encoding UTF-8 -d out\test src\cn\edu\whut\sept\zuul\*.java test\cn\edu\whut\sept\zuul\*.java
if errorlevel 1 exit /b 1

java -cp out\test cn.edu.whut.sept.zuul.AllTests
exit /b %errorlevel%
