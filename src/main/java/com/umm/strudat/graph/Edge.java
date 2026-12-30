package com.umm.strudat.graph;

public class Edge implements Comparable<Edge> {
    private final String sourceId;
    private final String targetId;
    private final double weight;
    private final String reason;

    public Edge(String sourceId, String targetId, double weight, String reason) {
        this.sourceId = sourceId;
        this.targetId = targetId;
        this.weight = Math.round(weight * 10000.0) / 10000.0;
        this.reason = reason == null ? "" : reason;
    }

    public String getSourceId() { return sourceId; }
    public String getTargetId() { return targetId; }
    public double getWeight() { return weight; }
    public String getReason() { return reason; }

    @Override
    public int compareTo(Edge other) {
        int cmp = Double.compare(this.weight, other.weight);
        if (cmp != 0) return cmp;
        String minA = this.sourceId.compareTo(this.targetId) <= 0 ? this.sourceId : this.targetId;
        String maxA = this.sourceId.compareTo(this.targetId) <= 0 ? this.targetId : this.sourceId;
        String minB = other.sourceId.compareTo(other.targetId) <= 0 ? other.sourceId : other.targetId;
        String maxB = other.sourceId.compareTo(other.targetId) <= 0 ? other.targetId : other.sourceId;
        cmp = minA.compareTo(minB);
        return cmp != 0 ? cmp : maxA.compareTo(maxB);
    }

    @Override
    public String toString() {
        return String.format("(%s -- %.4f -- %s | %s)", sourceId, weight, targetId, reason);
    }
}
