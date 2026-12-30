package com.umm.strudat.graph;

import com.umm.strudat.model.Putusan;
import com.umm.strudat.structures.*;
import java.util.Comparator;

public class PutusanGraph {
    private final CustomHashMap<String, Putusan> vertices = new CustomHashMap<>();
    private final CustomHashMap<String, CustomLinkedList<Edge>> adjacencyList = new CustomHashMap<>();
    private int edgeCount = 0;

    public boolean addVertex(Putusan putusan) {
        if (putusan == null) return false;
        String id = putusan.getCaseId();
        if (vertices.containsKey(id)) return false;
        vertices.put(id, putusan);
        adjacencyList.put(id, new CustomLinkedList<>());
        return true;
    }

    public boolean addEdge(String idA, String idB, double weight, String reason) {
        if (idA == null || idB == null || idA.equals(idB)) return false;
        if (!vertices.containsKey(idA) || !vertices.containsKey(idB) || weight < 0 || hasEdge(idA, idB)) return false;
        adjacencyList.get(idA).addLast(new Edge(idA, idB, weight, reason));
        adjacencyList.get(idB).addLast(new Edge(idB, idA, weight, reason));
        edgeCount++;
        return true;
    }

    public boolean removeEdge(String idA, String idB) {
        if (!hasEdge(idA, idB)) return false;
        removeDirectedEdge(idA, idB);
        removeDirectedEdge(idB, idA);
        edgeCount--;
        return true;
    }

    private void removeDirectedEdge(String from, String to) {
        CustomLinkedList<Edge> list = adjacencyList.get(from);
        if (list == null) return;
        CustomLinkedList.Node<Edge> curr = list.getHead();
        while (curr != null) {
            if (curr.data.getTargetId().equals(to)) { list.unlink(curr); return; }
            curr = curr.next;
        }
    }

    public boolean removeVertex(String caseId) {
        if (caseId == null || !vertices.containsKey(caseId)) return false;
        CustomLinkedList<Edge> neighbors = adjacencyList.get(caseId);
        if (neighbors != null) {
            CustomArrayList<Edge> snapshot = neighbors.toArrayList();
            for (int i = 0; i < snapshot.size(); i++) {
                removeDirectedEdge(snapshot.get(i).getTargetId(), caseId);
                edgeCount--;
            }
        }
        adjacencyList.remove(caseId);
        vertices.remove(caseId);
        return true;
    }

    public Putusan searchVertex(String caseId) { return vertices.get(caseId); }

    public boolean hasEdge(String idA, String idB) {
        CustomLinkedList<Edge> list = adjacencyList.get(idA);
        if (list == null) return false;
        CustomLinkedList.Node<Edge> curr = list.getHead();
        while (curr != null) {
            if (curr.data.getTargetId().equals(idB)) return true;
            curr = curr.next;
        }
        return false;
    }

    public CustomArrayList<Edge> getSortedNeighbors(String caseId) {
        CustomLinkedList<Edge> list = adjacencyList.get(caseId);
        if (list == null) return new CustomArrayList<>();
        CustomArrayList<Edge> arr = list.toArrayList();
        arr.sort(Comparator.comparing(Edge::getTargetId));
        return arr;
    }

    public static double computeSimilarityWeight(Putusan a, Putusan b) {
        double w = 0.0;
        if (a.isJenisKosong() || b.isJenisKosong()) w += 0.20;
        else if (!a.getJenisNarkotika().equalsIgnoreCase(b.getJenisNarkotika())) w += 0.35;

        if (a.isPasalKosong() || b.isPasalKosong()) w += 0.15;
        else if (!a.getPasalTerbukti().equalsIgnoreCase(b.getPasalTerbukti())) w += 0.25;

        if (a.getPengadilan().isEmpty() || b.getPengadilan().isEmpty()) w += 0.10;
        else if (!a.getPengadilan().equalsIgnoreCase(b.getPengadilan())) w += 0.15;

        w += 0.15 * Math.min(1.0, Math.abs(a.getVonisBulan() - b.getVonisBulan()) / 120.0);

        if (a.isBeratKosong() || b.isBeratKosong()) w += 0.05;
        else w += 0.10 * Math.min(1.0, Math.abs(a.getBeratGram() - b.getBeratGram()) / 50.0);

        return Math.round(w * 10000.0) / 10000.0;
    }

    public static String describeSimilarityReason(Putusan a, Putusan b) {
        StringBuilder sb = new StringBuilder();
        if (!a.isJenisKosong() && !b.isJenisKosong() && a.getJenisNarkotika().equalsIgnoreCase(b.getJenisNarkotika())) {
            sb.append("SamaJenis(").append(a.getJenisNarkotika()).append(")");
        }
        if (!a.isPasalKosong() && !b.isPasalKosong() && a.getPasalTerbukti().equalsIgnoreCase(b.getPasalTerbukti())) {
            if (sb.length() > 0) sb.append("+");
            sb.append("SamaPasal");
        }
        if (!a.getPengadilan().isEmpty() && a.getPengadilan().equalsIgnoreCase(b.getPengadilan())) {
            if (sb.length() > 0) sb.append("+");
            sb.append("SamaPN");
        }
        if (sb.length() > 0) sb.append("+");
        sb.append("dVonis=").append(Math.abs(a.getVonisBulan() - b.getVonisBulan())).append("bln");
        return sb.toString();
    }

    public void buildSimilarityEdges(double maxWeightThreshold) {
        clearAllEdges();
        CustomArrayList<String> ids = getSortedVertexIds();
        for (int i = 0; i < ids.size(); i++) {
            Putusan a = vertices.get(ids.get(i));
            for (int j = i + 1; j < ids.size(); j++) {
                Putusan b = vertices.get(ids.get(j));
                boolean sameJenis = !a.isJenisKosong() && !b.isJenisKosong()
                        && a.getJenisNarkotika().equalsIgnoreCase(b.getJenisNarkotika());
                boolean samePasal = !a.isPasalKosong() && !b.isPasalKosong()
                        && a.getPasalTerbukti().equalsIgnoreCase(b.getPasalTerbukti());
                if (sameJenis || samePasal) {
                    double w = computeSimilarityWeight(a, b);
                    if (w <= maxWeightThreshold) {
                        addEdge(a.getCaseId(), b.getCaseId(), w, describeSimilarityReason(a, b));
                    }
                }
            }
        }
    }

    public void clearAllEdges() {
        CustomArrayList<String> ids = vertices.keys();
        for (int i = 0; i < ids.size(); i++) adjacencyList.get(ids.get(i)).clear();
        edgeCount = 0;
    }

    public TraversalTrace bfs(String startCaseId) {
        CustomArrayList<String> visitOrder = new CustomArrayList<>(), logs = new CustomArrayList<>();
        int edgesExamined = 0;
        if (!vertices.containsKey(startCaseId)) {
            logs.add("Vertex awal tidak ditemukan: " + startCaseId);
            return new TraversalTrace("BFS", startCaseId, visitOrder, logs, 0);
        }
        CustomHashMap<String, Boolean> visited = new CustomHashMap<>();
        CustomQueue<String> queue = new CustomQueue<>();
        visited.put(startCaseId, Boolean.TRUE);
        queue.enqueue(startCaseId);
        logs.add("Init | Enqueue " + startCaseId + " | Queue=" + queue.snapshot());

        int step = 1;
        while (!queue.isEmpty()) {
            String curr = queue.dequeue();
            visitOrder.add(curr);
            CustomArrayList<Edge> neighbors = getSortedNeighbors(curr);
            for (int i = 0; i < neighbors.size(); i++) {
                edgesExamined++;
                String next = neighbors.get(i).getTargetId();
                if (!visited.containsKey(next)) {
                    visited.put(next, Boolean.TRUE);
                    queue.enqueue(next);
                }
            }
            logs.add(String.format("Step %02d | Dequeue %-6s | Queue=%s | VisitedOrder=%s",
                    step++, curr, queue.snapshot(), visitOrder));
        }
        return new TraversalTrace("BFS", startCaseId, visitOrder, logs, edgesExamined);
    }

    public TraversalTrace dfs(String startCaseId) {
        CustomArrayList<String> visitOrder = new CustomArrayList<>(), logs = new CustomArrayList<>();
        int edgesExamined = 0;
        if (!vertices.containsKey(startCaseId)) {
            logs.add("Vertex awal tidak ditemukan: " + startCaseId);
            return new TraversalTrace("DFS", startCaseId, visitOrder, logs, 0);
        }
        CustomHashMap<String, Boolean> visited = new CustomHashMap<>();
        CustomStack<String> stack = new CustomStack<>();
        stack.push(startCaseId);
        logs.add("Init | Push " + startCaseId + " | Stack=" + stack.snapshot());

        int step = 1;
        while (!stack.isEmpty()) {
            String curr = stack.pop();
            if (visited.containsKey(curr)) continue;
            visited.put(curr, Boolean.TRUE);
            visitOrder.add(curr);
            CustomArrayList<Edge> neighbors = getSortedNeighbors(curr);
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                edgesExamined++;
                String next = neighbors.get(i).getTargetId();
                if (!visited.containsKey(next)) stack.push(next);
            }
            logs.add(String.format("Step %02d | Visit %-6s | Stack=%s | VisitedOrder=%s",
                    step++, curr, stack.snapshot(), visitOrder));
        }
        return new TraversalTrace("DFS", startCaseId, visitOrder, logs, edgesExamined);
    }

    public CustomArrayList<CustomArrayList<String>> getConnectedComponents() {
        CustomArrayList<CustomArrayList<String>> comps = new CustomArrayList<>();
        CustomHashMap<String, Boolean> visited = new CustomHashMap<>();
        CustomArrayList<String> ids = getSortedVertexIds();
        for (int i = 0; i < ids.size(); i++) {
            String s = ids.get(i);
            if (!visited.containsKey(s)) {
                CustomArrayList<String> comp = bfs(s).getVisitOrder();
                for (int j = 0; j < comp.size(); j++) visited.put(comp.get(j), Boolean.TRUE);
                comps.add(comp);
            }
        }
        return comps;
    }

    public CustomArrayList<String> getIsolatedVertices() {
        CustomArrayList<String> isolated = new CustomArrayList<>();
        CustomArrayList<String> ids = getSortedVertexIds();
        for (int i = 0; i < ids.size(); i++) {
            if (adjacencyList.get(ids.get(i)).isEmpty()) isolated.add(ids.get(i));
        }
        return isolated;
    }

    public CustomArrayList<Edge> getAllUniqueEdges() {
        CustomArrayList<Edge> unique = new CustomArrayList<>();
        CustomArrayList<String> ids = getSortedVertexIds();
        for (int i = 0; i < ids.size(); i++) {
            String u = ids.get(i);
            CustomLinkedList.Node<Edge> curr = adjacencyList.get(u).getHead();
            while (curr != null) {
                if (u.compareTo(curr.data.getTargetId()) < 0) unique.add(curr.data);
                curr = curr.next;
            }
        }
        return unique;
    }

    public CustomArrayList<String> getSortedVertexIds() {
        CustomArrayList<String> ids = vertices.keys();
        ids.sort(String::compareTo);
        return ids;
    }

    public int vertexCount() { return vertices.size(); }
    public int edgeCount() { return edgeCount; }

    public boolean validateInvariant() {
        if (vertices.size() != adjacencyList.size()) return false;
        int totalDirected = 0;
        CustomArrayList<String> ids = vertices.keys();
        for (int i = 0; i < ids.size(); i++) {
            String u = ids.get(i);
            CustomLinkedList<Edge> list = adjacencyList.get(u);
            if (list == null) return false;
            CustomLinkedList.Node<Edge> curr = list.getHead();
            while (curr != null) {
                String v = curr.data.getTargetId();
                if (u.equals(v) || !vertices.containsKey(v) || curr.data.getWeight() < 0 || !hasEdge(v, u)) return false;
                totalDirected++;
                curr = curr.next;
            }
        }
        return totalDirected == edgeCount * 2;
    }
}
