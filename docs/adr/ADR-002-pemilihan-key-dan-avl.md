# ADR-002: Pemilihan Composite Key dan Self-Balancing AVL Tree

- **Status:** Diterima
- **Konteks:** Banyak putusan narkotika memiliki nilai `vonisBulan` yang sama (misal 48 bulan atau 60 bulan).
- **Keputusan:** Menggunakan composite key `(vonisBulan ASC, beratGram ASC [null terakhir], caseId ASC)` agar setiap key unik dan deterministik, serta menggunakan AVL Tree untuk mencegah degenerasi $O(n)$ saat input terurut.
- **Alternatif yang Dipertimbangkan:** BST murni (terdegenerasi menjadi tinggi $n$ pada data terurut).
