package com.umm.strudat.graph;

import com.umm.strudat.structures.CustomArrayList;

public class TraversalTrace {
    private final String algorithm;
    private final String startCaseId;
    private final CustomArrayList<String> visitOrder;
    private final CustomArrayList<String> stepLogs;
    private final int edgesExamined;

    public TraversalTrace(String algorithm, String startCaseId, CustomArrayList<String> visitOrder,
                          CustomArrayList<String> stepLogs, int edgesExamined) {
        this.algorithm = algorithm;
        this.startCaseId = startCaseId;
        this.visitOrder = visitOrder;
        this.stepLogs = stepLogs;
        this.edgesExamined = edgesExamined;
    }

    public String getAlgorithm() { return algorithm; }
    public String getStartCaseId() { return startCaseId; }
    public CustomArrayList<String> getVisitOrder() { return visitOrder; }
    public CustomArrayList<String> getStepLogs() { return stepLogs; }
    public int getVisitedCount() { return visitOrder.size(); }
    public int getEdgesExamined() { return edgesExamined; }
}
