package com.umm.strudat.analysis;

import com.umm.strudat.graph.*;
import com.umm.strudat.model.*;
import com.umm.strudat.mst.*;
import com.umm.strudat.structures.CustomArrayList;
import com.umm.strudat.tree.*;

public class PerformanceAnalyzer {
    public static String runFullBenchmark(CustomArrayList<Putusan> allRecords) {
        StringBuilder sb = new StringBuilder();
        int[] sizes = {10, 25, Math.min(50, allRecords.size())};

        sb.append("=================================================================================\n");
        sb.append("  ANALISIS KINERJA STRUKTUR DATA NON-LINIER (n = 10, 25, 50)\n");
        sb.append("=================================================================================\n\n");
        sb.append("1. PERBANDINGAN BST vs AVL TREE (URUTAN ASLI vs TERURUT)\n");
        sb.append(String.format("%-6s | %-8s | %-6s | %-8s | %-6s | %-8s | %-9s | %-10s | %-10s%n",
                "n", "Urutan", "H(BST)", "Cmp(BST)", "H(AVL)", "Cmp(AVL)", "Rot(AVL)", "tBST(us)", "tAVL(us)"));
        sb.append("---------------------------------------------------------------------------------\n");

        for (int n : sizes) {
            CustomArrayList<Putusan> subset = slice(allRecords, n);
            CustomArrayList<Putusan> sorted = subset.copy();
            sorted.sort(PutusanComparators.BY_VONIS_COMPOSITE);
            sb.append(measureTreeRow(n, "Asli", subset));
            sb.append(measureTreeRow(n, "Terurut", sorted));
        }

        sb.append("\n2. ANALISIS GRAPH (BFS/DFS) & MST / FOREST (KRUSKAL vs PRIM)\n");
        sb.append(String.format("%-4s | %-6s | %-5s | %-9s | %-9s | %-10s | %-10s | %-6s%n",
                "n", "Edges", "Komp", "BFS Visit", "DFS Visit", "Kruskal", "Prim", "Cocok?"));
        sb.append("---------------------------------------------------------------------------------\n");

        for (int n : sizes) {
            CustomArrayList<Putusan> subset = slice(allRecords, n);
            PutusanGraph g = new PutusanGraph();
            for (int i = 0; i < subset.size(); i++) g.addVertex(subset.get(i));
            g.buildSimilarityEdges(0.45);
            String startId = subset.get(0).getCaseId();
            TraversalTrace bfs = g.bfs(startId);
            TraversalTrace dfs = g.dfs(startId);
            MSTResult kruskal = KruskalMST.compute(g);
            MSTResult prim = PrimMST.compute(g);
            boolean match = Math.abs(kruskal.getTotalWeight() - prim.getTotalWeight()) < 0.0001;
            sb.append(String.format("%-4d | %-6d | %-5d | %-9d | %-9d | %-10.4f | %-10.4f | %-6s%n",
                    n, g.edgeCount(), kruskal.getComponentCount(),
                    bfs.getVisitedCount(), dfs.getVisitedCount(),
                    kruskal.getTotalWeight(), prim.getTotalWeight(), match ? "YA" : "TIDAK"));
        }
        return sb.toString();
    }

    private static String measureTreeRow(int n, String orderLabel, CustomArrayList<Putusan> data) {
        final int REPEATS = 5;
        long totalBstNs = 0, totalAvlNs = 0;
        PutusanBST lastBst = null;
        PutusanAVLTree lastAvl = null;
        for (int r = 0; r < REPEATS; r++) {
            PutusanBST bst = new PutusanBST(PutusanComparators.BY_VONIS_COMPOSITE);
            long t0 = System.nanoTime();
            for (int i = 0; i < data.size(); i++) bst.insert(data.get(i));
            totalBstNs += (System.nanoTime() - t0);
            lastBst = bst;

            PutusanAVLTree avl = new PutusanAVLTree(PutusanComparators.BY_VONIS_COMPOSITE);
            long t1 = System.nanoTime();
            for (int i = 0; i < data.size(); i++) avl.insert(data.get(i));
            totalAvlNs += (System.nanoTime() - t1);
            lastAvl = avl;
        }
        return String.format("%-6d | %-8s | %-6d | %-8d | %-6d | %-8d | %-9d | %-10.2f | %-10.2f%n",
                n, orderLabel, lastBst.height(), lastBst.getTotalComparisons(),
                lastAvl.height(), lastAvl.getTotalComparisons(), lastAvl.getTotalRotations(),
                (totalBstNs / (double) REPEATS) / 1000.0, (totalAvlNs / (double) REPEATS) / 1000.0);
    }

    private static CustomArrayList<Putusan> slice(CustomArrayList<Putusan> src, int n) {
        CustomArrayList<Putusan> out = new CustomArrayList<>(n);
        for (int i = 0; i < n && i < src.size(); i++) out.add(src.get(i));
        return out;
    }
}
