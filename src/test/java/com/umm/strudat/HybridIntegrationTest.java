package com.umm.strudat;

import com.umm.strudat.hybrid.NarkoCaseHybridIndex;
import com.umm.strudat.io.CsvPutusanLoader;
import com.umm.strudat.model.Putusan;
import com.umm.strudat.mst.MSTResult;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HybridIntegrationTest {
    @Test
    public void testFull50DatasetConsistency() throws Exception {
        CsvPutusanLoader.LoadReport report = CsvPutusanLoader.loadFromCsv("data/putusan-50.csv");
        assertEquals(50, report.records.size());
        NarkoCaseHybridIndex hybrid = new NarkoCaseHybridIndex(0.45);
        hybrid.loadAll(report.records);
        assertTrue(hybrid.validateAllInvariants());

        MSTResult k = hybrid.getKruskalMST(), p = hybrid.computePrimMST();
        assertEquals(k.getTotalWeight(), p.getTotalWeight(), 0.0001);

        Putusan bak = hybrid.findByCaseId("PN-002").copy();
        assertTrue(hybrid.delete("PN-002"));
        assertTrue(hybrid.validateAllInvariants());
        assertTrue(hybrid.insert(bak));
        assertTrue(hybrid.validateAllInvariants());
    }
}
