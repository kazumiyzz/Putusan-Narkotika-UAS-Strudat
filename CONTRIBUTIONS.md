# Catatan Kontribusi Anggota Kelompok (UAS Struktur Data)

> **Catatan:** Lengkapi nama, NIM, akun GitHub, nomor Issue, PR, dan hash Commit sesuai riwayat repository kelompok Anda sebelum membuat tag `uas-v1.0`.

| Anggota | NIM | Akun GitHub | Sub-CPMK | Issue & PR | Method & Test yang Dikerjakan | Dampak Perubahan |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| Anggota 1 (Isi Nama) | 2024xxxxxx | `@akun1` | Sub-CPMK 3, 4, 5 | Issue #1, #2, #5 / PR #1, #3, #5 | `PutusanAVLTree`, `PutusanBST`, `RangeSearch`, `KruskalMST`, `TreeStructureTest` | Indeks pohon seimbang $O(\log n)$ & MST Kruskal terverifikasi |
| Anggota 2 (Isi Nama) | 2024xxxxxx | `@akun2` | Sub-CPMK 3, 4, 5 | Issue #3, #4, #6 / PR #2, #4, #6 | `PutusanBinaryTree`, `PutusanGraph` (BFS/DFS), `PrimMST`, `NarkoCaseHybridIndex`, `GraphAndMSTTest` | Penelusuran kemiripan deterministik & sinkronisasi struktur hibrida |

## Daftar Review Teknis Antar Anggota
- PR #1 direview oleh Anggota 2: verifikasi kasus rotasi LR/RL saat penghapusan node 2 anak.
- PR #2 direview oleh Anggota 1: verifikasi penghapusan vertex bebas *dangling edge* pada adjacency list.
- PR #3 direview oleh Anggota 2: verifikasi kesesuaian total bobot Kruskal vs Prim pada contoh kecil dan 50 putusan.
- PR #4 direview oleh Anggota 1: verifikasi pemulihan invariant setelah operasi mutasi terpadu (`delete` & `update`).
