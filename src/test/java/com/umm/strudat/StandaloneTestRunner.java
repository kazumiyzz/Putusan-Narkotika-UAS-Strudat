package com.umm.strudat;

import com.umm.strudat.graph.*;
import com.umm.strudat.hybrid.NarkoCaseHybridIndex;
import com.umm.strudat.io.CsvPutusanLoader;
import com.umm.strudat.model.Putusan;
import com.umm.strudat.mst.*;
import com.umm.strudat.tree.*;

public class StandaloneTestRunner {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean cond) {
        if (cond) { passed++; System.out.println("  [PASS] " + name); }
        else { failed++; System.out.println("  [FAIL] " + name); }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== STANDALONE TEST SUITE ===");
        CsvPutusanLoader.LoadReport report = CsvPutusanLoader.loadFromCsv("data/putusan-50.csv");
        check("50 putusan unik dimuat", report.records.size() == 50);

        NarkoCaseHybridIndex hybrid = new NarkoCaseHybridIndex(0.45);
        hybrid.loadAll(report.records);
        check("Invariant terpadu valid", hybrid.validateAllInvariants());

        PutusanBST bst = new PutusanBST();
        PutusanAVLTree avl = new PutusanAVLTree();
        for (int i = 1; i <= 15; i++) {
            Putusan p = new Putusan("T-" + i, "No-" + i, "PN", "TDW-" + i, "Sabu", 1.0, "P112", i * 10, 0.0, 2025, "");
            bst.insert(p); avl.insert(p);
        }
        check("BST degenerate (h=15) vs AVL seimbang (h<=5)", bst.height() == 15 && avl.height() <= 5);
        check("AVL Range Search [40..80] == 5", avl.rangeSearchByVonis(40, 80).size() == 5);

        MSTResult k50 = hybrid.getKruskalMST(), p50 = hybrid.computePrimMST();
        check("Kruskal == Prim pada 50 putusan", Math.abs(k50.getTotalWeight() - p50.getTotalWeight()) < 0.0001);

        System.out.printf("=== SELESAI: %d PASS, %d FAIL ===%n", passed, failed);
        if (failed > 0) System.exit(1);
    }
}
