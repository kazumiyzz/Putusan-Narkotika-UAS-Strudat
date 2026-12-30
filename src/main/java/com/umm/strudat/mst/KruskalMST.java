package com.umm.strudat.mst;

import com.umm.strudat.graph.Edge;
import com.umm.strudat.graph.PutusanGraph;
import com.umm.strudat.structures.*;

public class KruskalMST {
    public static MSTResult compute(PutusanGraph graph) {
        CustomArrayList<String> vertices = graph.getSortedVertexIds();
        CustomArrayList<Edge> allEdges = graph.getAllUniqueEdges();

        DisjointSetUnion dsu = new DisjointSetUnion();
        for (int i = 0; i < vertices.size(); i++) dsu.makeSet(vertices.get(i));

        CustomMinHeap<Edge> minHeap = new CustomMinHeap<>(Edge::compareTo);
        for (int i = 0; i < allEdges.size(); i++) minHeap.insert(allEdges.get(i));

        CustomArrayList<Edge> selected = new CustomArrayList<>();
        CustomArrayList<String> logs = new CustomArrayList<>();
        double totalWeight = 0.0;
        int step = 1;

        while (!minHeap.isEmpty()) {
            Edge e = minHeap.extractMin();
            if (dsu.union(e.getSourceId(), e.getTargetId())) {
                selected.add(e);
                totalWeight += e.getWeight();
                logs.add(String.format("Step %03d | TERIMA %s -> TotalBobot=%.4f", step++, e, totalWeight));
            } else {
                logs.add(String.format("Step %03d | TOLAK  %s (membentuk siklus)", step++, e));
            }
        }
        return new MSTResult("Kruskal", selected, logs, totalWeight, vertices.size(), dsu.getComponentCount(), true);
    }
}
