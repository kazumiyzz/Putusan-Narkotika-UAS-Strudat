# Dokumentasi Metode, Kontrak Operasi, dan Kompleksitas

| Operasi | Kelas & Lokasi | Input / Output | Perubahan State & Invariant | Kompleksitas Waktu | Kompleksitas Ruang | Unit Test |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `insert` | `PutusanAVLTree.java` | Input: `Putusan`, Output: `boolean` | Menambah node, update tinggi, rotasi LL/RR/LR/RL jika `|bf|>1` | $O(\log n)$ | $O(\log n)$ stack | `TreeStructureTest` |
| `delete` | `PutusanAVLTree.java` | Input: `Putusan`, Output: `boolean` | Menangani leaf, 1 anak, 2 anak (inorder successor) + rebalance | $O(\log n)$ | $O(\log n)$ stack | `TreeStructureTest` |
| `search` | `PutusanAVLTree.java` | Input: `Putusan`, Output: `SearchResult` | Read-only; mengembalikan status, jumlah langkah, dan jalur node | $O(\log n)$ | $O(\log n)$ path | `TreeStructureTest` |
| `rangeSearchByVonis` | `PutusanAVLTree.java` | Input: `min, max`, Output: `CustomArrayList` | Pruning cabang di luar rentang vonis | $O(\log n + k)$ | $O(k)$ | `TreeStructureTest` |
| `addVertex` / `removeVertex` | `PutusanGraph.java` | Input: `Putusan`/`caseId`, Output: `boolean` | Menghapus vertex + seluruh edge terkait (nol dangling edge) | $O(1)$ / $O(\deg(v))$ | $O(V + E)$ | `GraphAndMSTTest` |
| `bfs` / `dfs` | `PutusanGraph.java` | Input: `startCaseId`, Output: `TraversalTrace` | Menggunakan `CustomQueue` / `CustomStack` + `visited` map | $O(V + E)$ | $O(V)$ | `GraphAndMSTTest` |
| `compute` (Kruskal) | `KruskalMST.java` | Input: `PutusanGraph`, Output: `MSTResult` | Urutkan edge via `CustomMinHeap`, deteksi siklus via DSU | $O(E \log E)$ | $O(V + E)$ | `GraphAndMSTTest` |
| `validateAllInvariants` | `NarkoCaseHybridIndex.java` | Input: -, Output: `boolean` | Cek ukuran identik di semua struktur + invariant BST/AVL/Graph/MST | $O(V + E)$ | $O(V)$ | `HybridIntegrationTest` |
