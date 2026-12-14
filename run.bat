@echo off
setlocal
cd /d "%~dp0"
java -jar "dist\compressx-1.0.jar" %*
exit /b %errorlevel%
