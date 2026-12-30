# Aplikasi Struktur Data Non-Linier Putusan Narkotika (UAS Struktur Data - UMM)

Proyek ini adalah implementasi lengkap **Ujian Akhir Semester (UAS) Mata Kuliah Struktur Data** Fakultas Teknik Universitas Muhammadiyah Malang, mengolah **50 putusan pengadilan narkotika** menggunakan struktur data non-linier buatan sendiri (**tanpa** koleksi bawaan `java.util` untuk penyimpanan/algoritma inti).

## Struktur Data Usulan: `NarkoCaseHybridIndex`
1. **Primary Hash Index** (`CustomHashMap<String, Putusan>`) — pencarian `caseId` $O(1)$.
2. **Tree, BST, dan AVL Tree** (`PutusanBinaryTree`, `PutusanBST`, `PutusanAVLTree`) — *composite key* `(vonisBulan, beratGram, caseId)` + fitur substantif **Range Search** $O(\log n + k)$.
3. **Vonis Bucket Index** (`CustomHashMap<Integer, CustomLinkedList<Putusan>>`) — fitur substantif pengelompokan vonis identik $O(1)$.
4. **Similarity Graph + MST/MSF** (`PutusanGraph`, `KruskalMST`, `PrimMST`) — adjacency list buatan sendiri, BFS/DFS dengan jejak Queue/Stack, dan verifikasi bobot minimum Kruskal vs Prim.

## Cara Membuka & Menjalankan di VS Code
1. Ekstrak file ZIP ini, lalu buka folder `Putusan-Narkotika-UAS-Strudat` di VS Code (`File -> Open Folder`).
2. Pastikan **JDK 17+** dan ekstensi **Extension Pack for Java** terpasang.
3. Jalankan dengan salah satu cara:
   - **VS Code Run & Debug (`F5`)**: Pilih `Jalankan MainApp (Mode Demo Otomatis)` atau `Menu Interaktif`.
   - **Maven**:
     ```bash
     mvn test
     mvn compile exec:java -Dexec.mainClass="com.umm.strudat.app.MainApp" -Dexec.args="--demo"
     ```
   - **Tanpa Maven**: Jalankan `./run.sh` (Linux/macOS) atau `run.bat` (Windows).

## Referensi Proyek Acuan
- Repository acuan: `https://github.com/galihww/Putusan-Strudat-Java.git`
- Pola OOP yang diadaptasi: pemisahan model domain (`Putusan`), utilitas I/O (`CsvPutusanLoader`), struktur data generik, dan pengujian terisolasi.

**Catatan Eksekusi di Windows (Alternatif jika `mvn` atau `.\run.bat` Gagal):** Apabila perintah `mvn` belum terpasang atau `.\run.bat` mengalami kendala *path* (misalnya karena folder proyek mengandung spasi), pastikan JDK 17+ sudah terpasang (`winget install EclipseAdoptium.Temurin.17.JDK`), lalu jalankan satu perintah berikut di terminal PowerShell di dalam folder proyek untuk mengompilasi seluruh *source code*, menjalankan `StandaloneTestRunner`, dan langsung mengeksekusi aplikasi utama dalam mode demo otomatis (hapus `--demo` di bagian akhir jika ingin masuk ke mode menu interaktif): `mkdir -Force out\main, out\test | Out-Null; $f = Get-ChildItem -Path src\main\java -Recurse -Filter *.java | ForEach-Object { $_.FullName }; javac -encoding UTF-8 -d out\main $f; if ($LASTEXITCODE -eq 0) { javac -encoding UTF-8 -cp out\main -d out\test src\test\java\com\umm\strudat\StandaloneTestRunner.java }; if ($LASTEXITCODE -eq 0) { java -cp "out\main;out\test" com.umm.strudat.StandaloneTestRunner }; if ($LASTEXITCODE -eq 0) { java -cp out\main com.umm.strudat.app.MainApp --demo }`.
