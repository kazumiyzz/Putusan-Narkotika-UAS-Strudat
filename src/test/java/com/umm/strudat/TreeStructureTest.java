package com.umm.strudat;

import com.umm.strudat.model.*;
import com.umm.strudat.tree.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TreeStructureTest {
    private Putusan sample(String id, int vonis, double berat) {
        return new Putusan(id, "No-" + id, "PN Malang", "TDW-" + id,
                "Sabu", berat, "Pasal 112 Ayat (1)", vonis, 800.0, 2025, "");
    }

    @Test
    public void testBinaryTreeInsertDeleteAndTraversals() {
        PutusanBinaryTree bt = new PutusanBinaryTree();
        for (int i = 1; i <= 6; i++) assertTrue(bt.insert(sample("P" + i, 40 + i, i)));
        assertFalse(bt.insert(sample("P1", 41, 1)));
        assertEquals(6, bt.inorder().size());
        assertTrue(bt.deleteByCaseId("P1"));
        assertEquals(5, bt.size());
        assertTrue(bt.validateInvariant());
    }

    @Test
    public void testBSTDeleteCasesAndAVLBalance() {
        PutusanBST bst = new PutusanBST(PutusanComparators.BY_VONIS_COMPOSITE);
        PutusanAVLTree avl = new PutusanAVLTree(PutusanComparators.BY_VONIS_COMPOSITE);
        for (int i = 1; i <= 15; i++) {
            Putusan p = sample(String.format("PN-%03d", i), i * 10, 1.0);
            bst.insert(p);
            avl.insert(p);
        }
        assertEquals(15, bst.height());
        assertTrue(avl.height() <= 5);
        assertTrue(avl.getTotalRotations() > 0);
        assertEquals(5, avl.rangeSearchByVonis(40, 80).size());
        assertTrue(bst.validateInvariant() && avl.validateInvariant());
    }
}
