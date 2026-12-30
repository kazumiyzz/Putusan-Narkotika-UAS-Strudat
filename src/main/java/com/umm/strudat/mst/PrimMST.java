package com.umm.strudat.mst;

import com.umm.strudat.graph.Edge;
import com.umm.strudat.graph.PutusanGraph;
import com.umm.strudat.structures.*;

public class PrimMST {
    public static MSTResult compute(PutusanGraph graph) {
        CustomArrayList<String> vertices = graph.getSortedVertexIds();
        CustomHashMap<String, Boolean> visited = new CustomHashMap<>();
        CustomArrayList<Edge> selected = new CustomArrayList<>();
        CustomArrayList<String> logs = new CustomArrayList<>();
        double totalWeight = 0.0;
        int components = 0, step = 1;

        for (int i = 0; i < vertices.size(); i++) {
            String start = vertices.get(i);
            if (visited.containsKey(start)) continue;

            components++;
            visited.put(start, Boolean.TRUE);
            logs.add(String.format("Komponen #%d dimulai dari vertex %s", components, start));

            CustomMinHeap<Edge> pq = new CustomMinHeap<>(Edge::compareTo);
            CustomArrayList<Edge> initNeighbors = graph.getSortedNeighbors(start);
            for (int j = 0; j < initNeighbors.size(); j++) pq.insert(initNeighbors.get(j));

            while (!pq.isEmpty()) {
                Edge e = pq.extractMin();
                String target = e.getTargetId();
                if (visited.containsKey(target)) {
                    logs.add(String.format("Step %03d | TOLAK  %s (target sudah visited)", step++, e));
                    continue;
                }
                visited.put(target, Boolean.TRUE);
                selected.add(e);
                totalWeight += e.getWeight();
                logs.add(String.format("Step %03d | TERIMA %s -> TotalBobot=%.4f", step++, e, totalWeight));

                CustomArrayList<Edge> nextNeighbors = graph.getSortedNeighbors(target);
                for (int j = 0; j < nextNeighbors.size(); j++) {
                    Edge cand = nextNeighbors.get(j);
                    if (!visited.containsKey(cand.getTargetId())) pq.insert(cand);
                }
            }
        }
        return new MSTResult("Prim", selected, logs, totalWeight, vertices.size(), components, true);
    }
}
