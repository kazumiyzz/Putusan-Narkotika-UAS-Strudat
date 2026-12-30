package com.umm.strudat.model;

import java.util.Comparator;

/**
 * Kumpulan Comparator untuk pengurutan key majemuk (composite key) pada Tree/BST/AVL.
 * Menggunakan caseId sebagai pemecah seri (tie-breaker) deterministik.
 */
public final class PutusanComparators {

    private PutusanComparators() {}

    public static final Comparator<Putusan> BY_VONIS_COMPOSITE = new Comparator<Putusan>() {
        @Override
        public int compare(Putusan a, Putusan b) {
            int cmp = Integer.compare(a.getVonisBulan(), b.getVonisBulan());
            if (cmp != 0) return cmp;

            Double ba = a.getBeratGram();
            Double bb = b.getBeratGram();
            if (ba == null && bb != null) return 1;
            if (ba != null && bb == null) return -1;
            if (ba != null && bb != null) {
                cmp = Double.compare(ba, bb);
                if (cmp != 0) return cmp;
            }
            return a.getCaseId().compareTo(b.getCaseId());
        }
    };

    public static final Comparator<Putusan> BY_CASE_ID = new Comparator<Putusan>() {
        @Override
        public int compare(Putusan a, Putusan b) {
            return a.getCaseId().compareTo(b.getCaseId());
        }
    };
}
