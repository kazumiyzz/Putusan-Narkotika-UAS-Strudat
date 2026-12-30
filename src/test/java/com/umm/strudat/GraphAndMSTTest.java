package com.umm.strudat;

import com.umm.strudat.graph.*;
import com.umm.strudat.model.Putusan;
import com.umm.strudat.mst.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GraphAndMSTTest {
    private Putusan v(String id) {
        return new Putusan(id, "No-" + id, "PN Malang", "TDW-" + id,
                "Sabu", 1.0, "Pasal 112 Ayat (1)", 48, 800.0, 2025, "");
    }

    @Test
    public void testGraphAndManualMST() {
        PutusanGraph g = new PutusanGraph();
        for (String id : new String[]{"A", "B", "C", "D", "E"}) g.addVertex(v(id));
        g.addEdge("A", "B", 1.0, "e1");
        g.addEdge("B", "C", 2.0, "e2");
        g.addEdge("A", "C", 5.0, "e3");
        g.addEdge("C", "D", 3.0, "e4");
        g.addEdge("D", "E", 6.0, "e5");

        MSTResult k = KruskalMST.compute(g);
        MSTResult p = PrimMST.compute(g);
        assertTrue(k.isValidSpanningStructure() && p.isValidSpanningStructure());
        assertEquals(12.0, k.getTotalWeight(), 0.0001);
        assertEquals(12.0, p.getTotalWeight(), 0.0001);

        assertTrue(g.removeVertex("C"));
        assertTrue(g.validateInvariant());
        assertFalse(g.hasEdge("A", "C"));
    }
}
