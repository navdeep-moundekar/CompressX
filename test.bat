@echo off
setlocal
cd /d "%~dp0"
call build.bat || exit /b 1
if not exist target\test-classes mkdir target\test-classes
(for /r src\test\java %%f in (*.java) do @echo "%%f") > target\test-sources.txt
javac --release 17 -cp target\classes -d target\test-classes @target\test-sources.txt || exit /b 1
java -cp "target\classes;target\test-classes" com.compressx.SelfTest
exit /b %errorlevel%
