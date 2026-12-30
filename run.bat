@echo off
if not exist out\main mkdir out\main
if not exist out\test mkdir out\test
echo [1/3] Mengompilasi source utama...
(for /r src\main\java %%f in (*.java) do @echo "%%f") > sources.txt
javac -encoding UTF-8 -d out\main @sources.txt
del sources.txt
if errorlevel 1 goto :err
echo [2/3] Mengompilasi StandaloneTestRunner...
javac -encoding UTF-8 -cp out\main -d out\test src\test\java\com\umm\strudat\StandaloneTestRunner.java
if errorlevel 1 goto :err
echo [3/3] Menjalankan StandaloneTestRunner...
java -cp "out\main;out\test" com.umm.strudat.StandaloneTestRunner
echo.
echo Untuk menjalankan aplikasi utama:
echo   java -cp out\main com.umm.strudat.app.MainApp --demo
echo   java -cp out\main com.umm.strudat.app.MainApp
pause
goto :eof
:err
echo Kompilasi gagal. Periksa pesan error di atas.
pause
