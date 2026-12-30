package com.umm.strudat.mst;

import com.umm.strudat.graph.Edge;
import com.umm.strudat.structures.CustomArrayList;

public class MSTResult {
    private final String algorithmName;
    private final CustomArrayList<Edge> selectedEdges;
    private final CustomArrayList<String> decisionLogs;
    private final double totalWeight;
    private final int vertexCount;
    private final int componentCount;
    private final boolean acyclic;

    public MSTResult(String algorithmName, CustomArrayList<Edge> selectedEdges, CustomArrayList<String> decisionLogs,
                     double totalWeight, int vertexCount, int componentCount, boolean acyclic) {
        this.algorithmName = algorithmName;
        this.selectedEdges = selectedEdges;
        this.decisionLogs = decisionLogs;
        this.totalWeight = Math.round(totalWeight * 10000.0) / 10000.0;
        this.vertexCount = vertexCount;
        this.componentCount = componentCount;
        this.acyclic = acyclic;
    }

    public String getAlgorithmName() { return algorithmName; }
    public CustomArrayList<Edge> getSelectedEdges() { return selectedEdges; }
    public CustomArrayList<String> getDecisionLogs() { return decisionLogs; }
    public double getTotalWeight() { return totalWeight; }
    public int getVertexCount() { return vertexCount; }
    public int getComponentCount() { return componentCount; }
    public boolean isForest() { return componentCount > 1; }
    public boolean isAcyclic() { return acyclic; }

    public boolean isValidSpanningStructure() {
        int expectedEdges = Math.max(0, vertexCount - componentCount);
        return acyclic && selectedEdges.size() == expectedEdges;
    }
}
