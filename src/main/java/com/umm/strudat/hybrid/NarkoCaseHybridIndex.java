package com.umm.strudat.hybrid;

import com.umm.strudat.graph.PutusanGraph;
import com.umm.strudat.model.Putusan;
import com.umm.strudat.model.PutusanComparators;
import com.umm.strudat.mst.KruskalMST;
import com.umm.strudat.mst.MSTResult;
import com.umm.strudat.mst.PrimMST;
import com.umm.strudat.structures.*;
import com.umm.strudat.tree.*;

public class NarkoCaseHybridIndex {
    public static final double DEFAULT_EDGE_THRESHOLD = 0.45;

    private final CustomHashMap<String, Putusan> primaryIndex = new CustomHashMap<>();
    private final CustomHashMap<Integer, CustomLinkedList<Putusan>> vonisBuckets = new CustomHashMap<>();
    private final PutusanBinaryTree binaryTree = new PutusanBinaryTree();
    private final PutusanBST bst = new PutusanBST(PutusanComparators.BY_VONIS_COMPOSITE);
    private final PutusanAVLTree avlTree = new PutusanAVLTree(PutusanComparators.BY_VONIS_COMPOSITE);
    private final PutusanGraph graph = new PutusanGraph();
    private final double edgeThreshold;
    private MSTResult cachedKruskalMST;

    public NarkoCaseHybridIndex() { this(DEFAULT_EDGE_THRESHOLD); }
    public NarkoCaseHybridIndex(double edgeThreshold) { this.edgeThreshold = edgeThreshold; }

    public int loadAll(CustomArrayList<Putusan> list) {
        int inserted = 0;
        for (int i = 0; i < list.size(); i++) {
            if (insertWithoutGraphRebuild(list.get(i))) inserted++;
        }
        rebuildGraphAndMST();
        return inserted;
    }

    private boolean insertWithoutGraphRebuild(Putusan putusan) {
        if (putusan == null || primaryIndex.containsKey(putusan.getCaseId())) return false;
        primaryIndex.put(putusan.getCaseId(), putusan);
        addToVonisBucket(putusan);
        binaryTree.insert(putusan);
        bst.insert(putusan);
        avlTree.insert(putusan);
        graph.addVertex(putusan);
        return true;
    }

    public boolean insert(Putusan putusan) {
        boolean ok = insertWithoutGraphRebuild(putusan);
        if (ok) rebuildGraphAndMST();
        return ok;
    }

    public boolean delete(String caseId) {
        Putusan existing = primaryIndex.get(caseId);
        if (existing == null) return false;
        primaryIndex.remove(caseId);
        removeFromVonisBucket(existing);
        binaryTree.deleteByCaseId(caseId);
        bst.delete(existing);
        avlTree.delete(existing);
        graph.removeVertex(caseId);
        cachedKruskalMST = KruskalMST.compute(graph);
        return true;
    }

    public boolean update(Putusan updated) {
        if (updated == null || !primaryIndex.containsKey(updated.getCaseId())) return false;
        delete(updated.getCaseId());
        return insert(updated);
    }

    public Putusan findByCaseId(String caseId) { return primaryIndex.get(caseId); }

    public CustomArrayList<Putusan> findByVonisBucket(int vonisBulan) {
        CustomLinkedList<Putusan> bucket = vonisBuckets.get(vonisBulan);
        return bucket == null ? new CustomArrayList<>() : bucket.toArrayList();
    }

    public CustomArrayList<Putusan> rangeSearchByVonis(int minVonis, int maxVonis) {
        return avlTree.rangeSearchByVonis(minVonis, maxVonis);
    }

    public void rebuildGraphAndMST() {
        graph.buildSimilarityEdges(edgeThreshold);
        cachedKruskalMST = KruskalMST.compute(graph);
    }

    public MSTResult getKruskalMST() {
        if (cachedKruskalMST == null) cachedKruskalMST = KruskalMST.compute(graph);
        return cachedKruskalMST;
    }

    public MSTResult computePrimMST() { return PrimMST.compute(graph); }

    private void addToVonisBucket(Putusan p) {
        CustomLinkedList<Putusan> bucket = vonisBuckets.get(p.getVonisBulan());
        if (bucket == null) { bucket = new CustomLinkedList<>(); vonisBuckets.put(p.getVonisBulan(), bucket); }
        bucket.addLast(p);
    }

    private void removeFromVonisBucket(Putusan p) {
        CustomLinkedList<Putusan> bucket = vonisBuckets.get(p.getVonisBulan());
        if (bucket != null) {
            bucket.remove(p);
            if (bucket.isEmpty()) vonisBuckets.remove(p.getVonisBulan());
        }
    }

    public int size() { return primaryIndex.size(); }
    public PutusanBinaryTree getBinaryTree() { return binaryTree; }
    public PutusanBST getBST() { return bst; }
    public PutusanAVLTree getAVLTree() { return avlTree; }
    public PutusanGraph getGraph() { return graph; }
    public double getEdgeThreshold() { return edgeThreshold; }

    public boolean validateAllInvariants() {
        int n = primaryIndex.size();
        if (binaryTree.size() != n || bst.size() != n || avlTree.size() != n || graph.vertexCount() != n) return false;
        int bucketTotal = 0;
        CustomArrayList<CustomLinkedList<Putusan>> allBuckets = vonisBuckets.values();
        for (int i = 0; i < allBuckets.size(); i++) bucketTotal += allBuckets.get(i).size();
        if (bucketTotal != n) return false;
        return binaryTree.validateInvariant() && bst.validateInvariant() && avlTree.validateInvariant()
                && graph.validateInvariant() && (cachedKruskalMST == null || cachedKruskalMST.isValidSpanningStructure());
    }
}
