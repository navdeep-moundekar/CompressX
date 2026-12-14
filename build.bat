@echo off
setlocal
cd /d "%~dp0"
where javac >nul 2>&1 || (echo Install JDK 17 or newer and add it to PATH. & exit /b 1)
if not exist target mkdir target
if not exist target\classes mkdir target\classes
if not exist dist mkdir dist
(for /r src\main\java %%f in (*.java) do @echo "%%f") > target\sources.txt
javac --release 17 -d target\classes @target\sources.txt || exit /b 1
jar --create --file dist\compressx-1.0.jar --main-class com.compressx.Main -C target\classes . || exit /b 1
echo Build complete.
