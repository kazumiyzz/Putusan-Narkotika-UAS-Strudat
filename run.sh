#!/usr/bin/env bash
set -e
mkdir -p out/main out/test
echo "[1/3] Mengompilasi source utama..."
javac -encoding UTF-8 -d out/main $(find src/main/java -name "*.java")
echo "[2/3] Mengompilasi StandaloneTestRunner..."
javac -encoding UTF-8 -cp out/main -d out/test src/test/java/com/umm/strudat/StandaloneTestRunner.java
echo "[3/3] Menjalankan StandaloneTestRunner..."
java -cp out/main:out/test com.umm.strudat.StandaloneTestRunner
echo ""
echo "Untuk menjalankan aplikasi utama:"
echo "  java -cp out/main com.umm.strudat.app.MainApp --demo"
echo "  java -cp out/main com.umm.strudat.app.MainApp"
