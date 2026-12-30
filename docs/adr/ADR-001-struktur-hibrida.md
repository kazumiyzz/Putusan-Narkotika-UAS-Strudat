# ADR-001: Pemilihan Struktur Data Hibrida `NarkoCaseHybridIndex`

- **Status:** Diterima
- **Konteks:** Struktur linier pada UTS (Array/LinkedList) membutuhkan $O(n)$ untuk pencarian rentang vonis dan tidak mampu memetakan jaringan kemiripan perkara.
- **Keputusan:** Menggabungkan `CustomHashMap` (Primary Index + Vonis Bucket), `PutusanAVLTree` (indeks terurut & range search), serta `PutusanGraph` + `KruskalMST`.
- **Alternatif yang Dipertimbangkan:** Hanya menggunakan BST tanpa HashMap (akses `caseId` melambat saat key utama adalah vonis).
- **Trade-off:** Memori tambahan $O(n)$ untuk memelihara multi-indeks, namun pencarian `caseId` menjadi $O(1)$, bucket vonis $O(1)$, dan range search $O(\log n + k)$.
