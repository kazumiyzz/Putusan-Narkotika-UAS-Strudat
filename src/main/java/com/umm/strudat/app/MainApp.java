package com.umm.strudat.app;

import com.umm.strudat.analysis.PerformanceAnalyzer;
import com.umm.strudat.graph.*;
import com.umm.strudat.hybrid.NarkoCaseHybridIndex;
import com.umm.strudat.io.CsvPutusanLoader;
import com.umm.strudat.model.Putusan;
import com.umm.strudat.mst.MSTResult;
import com.umm.strudat.structures.CustomArrayList;
import com.umm.strudat.tree.SearchResult;
import java.io.IOException;
import java.util.Scanner;

public class MainApp {
    private static final String DEFAULT_CSV_PATH = "data/putusan-50.csv";

    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println("  APLIKASI STRUKTUR DATA PUTUSAN NARKOTIKA (UAS STRUDAT UMM)");
        System.out.println("  Struktur Usulan: NarkoCaseHybridIndex (AVL + Bucket + Graph/MST)");
        System.out.println("=================================================================");

        CsvPutusanLoader.LoadReport report;
        try {
            report = CsvPutusanLoader.loadFromCsv(DEFAULT_CSV_PATH);
        } catch (IOException e) {
            System.err.println("Gagal membaca dataset di " + DEFAULT_CSV_PATH + ": " + e.getMessage());
            return;
        }

        NarkoCaseHybridIndex hybrid = new NarkoCaseHybridIndex(0.45);
        hybrid.loadAll(report.records);
        System.out.printf("Dataset dimuat: %d putusan unik | Invariant Valid: %s%n",
                report.records.size(), hybrid.validateAllInvariants());

        if (args.length > 0 && "--demo".equalsIgnoreCase(args[0])) {
            runAutoDemo(hybrid, report.records);
            return;
        }

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n---------------------- MENU UTAMA ----------------------");
            System.out.println("1. Ringkasan Dataset & Validasi Invariant 50 Putusan");
            System.out.println("2. Demo Tree (BinaryTree, BST, AVL + Traversal & Search)");
            System.out.println("3. Demo Fitur Substantif (Range Search AVL & Bucket Vonis)");
            System.out.println("4. Demo Graph (BFS & DFS + Jejak Queue/Stack + Komponen)");
            System.out.println("5. Demo MST / Forest (Kruskal vs Prim + Verifikasi Biaya)");
            System.out.println("6. Demo Perubahan Terpadu (Insert, Update, Delete & Pulihkan)");
            System.out.println("7. Jalankan Analisis Kinerja (n = 10, 25, 50)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu [0-7]: ");
            String choice = scanner.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1": showDatasetSummary(hybrid); break;
                case "2": demoTrees(hybrid); break;
                case "3": demoSubstantiveFeatures(hybrid, scanner); break;
                case "4": demoGraphTraversals(hybrid); break;
                case "5": demoMST(hybrid); break;
                case "6": demoIntegratedMutation(hybrid); break;
                case "7": System.out.println(PerformanceAnalyzer.runFullBenchmark(report.records)); break;
                case "0": System.out.println("Program selesai."); scanner.close(); return;
                default: System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static void runAutoDemo(NarkoCaseHybridIndex hybrid, CustomArrayList<Putusan> records) {
        showDatasetSummary(hybrid);
        demoTrees(hybrid);
        System.out.println("\n[FITUR SUBSTANTIF] Range Search 48..60 bln: " + hybrid.rangeSearchByVonis(48, 60).size() + " putusan");
        System.out.println("[FITUR SUBSTANTIF] Bucket Vonis == 48 bln : " + hybrid.findByVonisBucket(48).size() + " putusan");
        demoGraphTraversals(hybrid);
        demoMST(hybrid);
        demoIntegratedMutation(hybrid);
        System.out.println(PerformanceAnalyzer.runFullBenchmark(records));
    }

    private static void showDatasetSummary(NarkoCaseHybridIndex hybrid) {
        System.out.println("Total Record        : " + hybrid.size());
        System.out.println("Binary Tree         : size=" + hybrid.getBinaryTree().size() + ", height=" + hybrid.getBinaryTree().height());
        System.out.println("BST                 : size=" + hybrid.getBST().size() + ", height=" + hybrid.getBST().height());
        System.out.println("AVL Tree            : size=" + hybrid.getAVLTree().size() + ", height=" + hybrid.getAVLTree().height()
                + ", rotations=" + hybrid.getAVLTree().getRotationSummary());
        System.out.println("Similarity Graph    : V=" + hybrid.getGraph().vertexCount() + ", E=" + hybrid.getGraph().edgeCount());
        System.out.println("All Invariants Valid: " + hybrid.validateAllInvariants());
    }

    private static void demoTrees(NarkoCaseHybridIndex hybrid) {
        CustomArrayList<Putusan> inorder = hybrid.getAVLTree().inorder();
        System.out.println("5 Putusan Terawal (Inorder AVL):");
        for (int i = 0; i < Math.min(5, inorder.size()); i++) System.out.println("  " + (i + 1) + ". " + inorder.get(i).toShortString());
        Putusan target = hybrid.findByCaseId("PN-025");
        if (target != null) {
            SearchResult<Putusan> rBst = hybrid.getBST().search(target);
            SearchResult<Putusan> rAvl = hybrid.getAVLTree().search(target);
            System.out.println("Search PN-025 BST: steps=" + rBst.getSteps() + ", path=" + rBst.getPath());
            System.out.println("Search PN-025 AVL: steps=" + rAvl.getSteps() + ", path=" + rAvl.getPath());
        }
    }

    private static void demoSubstantiveFeatures(NarkoCaseHybridIndex hybrid, Scanner scanner) {
        System.out.print("Batas bawah vonis (bulan): ");
        int minV = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Batas atas vonis (bulan): ");
        int maxV = Integer.parseInt(scanner.nextLine().trim());
        CustomArrayList<Putusan> range = hybrid.rangeSearchByVonis(minV, maxV);
        System.out.println("Range Search [" + minV + ".." + maxV + "] -> " + range.size() + " putusan:");
        for (int i = 0; i < range.size(); i++) System.out.println("  - " + range.get(i).toShortString());
        CustomArrayList<Putusan> bucket = hybrid.findByVonisBucket(minV);
        System.out.println("Bucket Vonis O(1) vonis==" + minV + " -> " + bucket.size() + " putusan.");
    }

    private static void demoGraphTraversals(NarkoCaseHybridIndex hybrid) {
        PutusanGraph g = hybrid.getGraph();
        System.out.println("Komponen Terhubung: " + g.getConnectedComponents().size() + " | Terisolasi: " + g.getIsolatedVertices());
        TraversalTrace bfs = g.bfs("PN-001"), dfs = g.dfs("PN-001");
        System.out.println("BFS PN-001: visited=" + bfs.getVisitedCount() + ", edges=" + bfs.getEdgesExamined());
        System.out.println("DFS PN-001: visited=" + dfs.getVisitedCount() + ", edges=" + dfs.getEdgesExamined());
    }

    private static void demoMST(NarkoCaseHybridIndex hybrid) {
        MSTResult k = hybrid.getKruskalMST(), p = hybrid.computePrimMST();
        System.out.printf("Kruskal: komponen=%d, edges=%d, total=%.4f, valid=%s%n",
                k.getComponentCount(), k.getSelectedEdges().size(), k.getTotalWeight(), k.isValidSpanningStructure());
        System.out.printf("Prim   : komponen=%d, edges=%d, total=%.4f, valid=%s%n",
                p.getComponentCount(), p.getSelectedEdges().size(), p.getTotalWeight(), p.isValidSpanningStructure());
    }

    private static void demoIntegratedMutation(NarkoCaseHybridIndex hybrid) {
        Putusan orig = hybrid.findByCaseId("PN-001").copy();
        hybrid.delete("PN-001");
        System.out.printf("Setelah DELETE PN-001  -> size=%d, invariant=%s%n", hybrid.size(), hybrid.validateAllInvariants());
        hybrid.insert(orig);
        System.out.printf("Setelah RESTORE PN-001 -> size=%d, invariant=%s%n", hybrid.size(), hybrid.validateAllInvariants());
    }
}
