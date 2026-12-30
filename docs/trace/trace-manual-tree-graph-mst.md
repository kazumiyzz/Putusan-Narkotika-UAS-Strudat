# Trace Manual Contoh Kecil (5-6 Record)

## 1. Trace Manual BST & AVL (Input Terurut: 10, 20, 30, 40, 50)
- **BST**: Membentuk rantai miring kanan (`10 -> 20 -> 30 -> 40 -> 50`), tinggi = 5, rotasi = 0.
- **AVL**:
  1. Insert 10, 20, 30 -> RR imbalance di 10 -> **Rotate Left(10)** -> root menjadi `20(left=10, right=30)`.
  2. Insert 40, 50 -> RR imbalance di 30 -> **Rotate Left(30)** -> tinggi akhir = 3, total rotasi = 2.
  3. **Inorder**: `[10, 20, 30, 40, 50]` (identik dan terurut ketat).

## 2. Trace Manual BFS vs DFS pada Graph 5 Vertex (A, B, C, D, E terisolasi)
Edge: `(A-B: 1.0), (B-C: 2.0), (A-C: 5.0), (C-D: 3.0)`
- **BFS dari A**:
  - Init: Queue `[A]`, Visited `{A}`
  - Dequeue A -> enqueue B, C -> Queue `[B, C]`
  - Dequeue B -> C sudah visited -> Queue `[C]`
  - Dequeue C -> enqueue D -> Queue `[D]`
  - Dequeue D -> Queue `[]`
  - **Urutan Kunjungan BFS**: `A -> B -> C -> D` (E terisolasi di komponen #2).
- **DFS dari A (Stack)**:
  - Push A -> Pop A, push C lalu B -> Stack `[TOP-> B, C]`
  - Pop B, push C -> Pop C, push D -> Pop D
  - **Urutan Kunjungan DFS**: `A -> B -> C -> D`.

## 3. Trace Manual MST Kruskal (Graph 5 Vertex di atas + Edge D-E: 6.0)
Edge terurut: `(A-B: 1.0)`, `(B-C: 2.0)`, `(C-D: 3.0)`, `(A-C: 5.0)`, `(D-E: 6.0)`.
1. `(A-B: 1.0)` -> **TERIMA** (total = 1.0)
2. `(B-C: 2.0)` -> **TERIMA** (total = 3.0)
3. `(C-D: 3.0)` -> **TERIMA** (total = 6.0)
4. `(A-C: 5.0)` -> **TOLAK** (membentuk siklus A-B-C-A)
5. `(D-E: 6.0)` -> **TERIMA** (total = 12.0)
- **Hasil Akhir**: 4 edge ($n - 1 = 5 - 1$), bebas siklus, total biaya minimum = **12.0** (identik dengan hasil `PrimMST` di `GraphAndMSTTest`).
