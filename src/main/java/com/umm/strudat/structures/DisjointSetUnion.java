package com.umm.strudat.structures;

public class DisjointSetUnion {
    private final CustomHashMap<String, String> parent = new CustomHashMap<>();
    private final CustomHashMap<String, Integer> rank = new CustomHashMap<>();
    private int componentCount = 0;

    public void makeSet(String id) {
        if (!parent.containsKey(id)) {
            parent.put(id, id);
            rank.put(id, 0);
            componentCount++;
        }
    }

    public String find(String id) {
        String p = parent.get(id);
        if (p == null) throw new IllegalArgumentException("Elemen tidak terdaftar di DSU: " + id);
        if (!p.equals(id)) {
            String root = find(p);
            parent.put(id, root);
            return root;
        }
        return id;
    }

    public boolean union(String a, String b) {
        String rootA = find(a);
        String rootB = find(b);
        if (rootA.equals(rootB)) return false;
        int rankA = rank.get(rootA);
        int rankB = rank.get(rootB);
        if (rankA < rankB) parent.put(rootA, rootB);
        else if (rankA > rankB) parent.put(rootB, rootA);
        else { parent.put(rootB, rootA); rank.put(rootA, rankA + 1); }
        componentCount--;
        return true;
    }

    public boolean isConnected(String a, String b) { return find(a).equals(find(b)); }
    public int getComponentCount() { return componentCount; }
}
