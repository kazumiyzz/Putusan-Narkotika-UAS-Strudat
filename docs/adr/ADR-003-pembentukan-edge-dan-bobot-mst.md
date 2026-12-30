# ADR-003: Aturan Pembentukan Edge Kemiripan dan Algoritma MST Kruskal

- **Status:** Diterima
- **Konteks:** Diperlukan bobot non-negatif yang objektif, ternormalisasi, dan menangani atribut kosong (seperti `beratGram` kosong pada PN-024 atau `jenisNarkotika` kosong pada PN-050).
- **Formula Bobot $w(u,v) \in [0, 1]$:**
  - `jenisNarkotika`: 0.00 (sama), 0.20 (salah satu kosong), 0.35 (beda)
  - `pasalTerbukti`: 0.00 (sama), 0.15 (salah satu kosong), 0.25 (beda)
  - `pengadilan`: 0.00 (sama), 0.10 (salah satu kosong), 0.15 (beda)
  - `vonisBulan`: $0.15 \times \min(1, |v_u - v_v|/120)$
  - `beratGram`: $0.10 \times \min(1, |b_u - b_v|/50)$ (0.05 jika salah satu kosong)
- **Keputusan MST:** Memilih **Kruskal** dengan `CustomMinHeap` + `DisjointSetUnion` karena secara alami menangani graph terputus menjadi **Minimum Spanning Forest** ($n - k$ edge), dan diverifikasi dengan **Prim** sebagai pembanding independen.
