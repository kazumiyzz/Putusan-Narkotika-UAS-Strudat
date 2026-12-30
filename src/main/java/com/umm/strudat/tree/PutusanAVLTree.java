package com.umm.strudat.tree;

import com.umm.strudat.model.Putusan;
import com.umm.strudat.model.PutusanComparators;
import com.umm.strudat.structures.CustomArrayList;
import com.umm.strudat.structures.CustomQueue;
import java.util.Comparator;

public class PutusanAVLTree {
    private TreeNode<Putusan> root;
    private int size;
    private final Comparator<Putusan> comparator;
    private long totalComparisons;
    private int llRotations, rrRotations, lrRotations, rlRotations;

    public PutusanAVLTree() { this(PutusanComparators.BY_VONIS_COMPOSITE); }
    public PutusanAVLTree(Comparator<Putusan> comparator) { this.comparator = comparator; }

    private int nodeHeight(TreeNode<Putusan> node) { return node == null ? 0 : node.height; }
    private void updateHeight(TreeNode<Putusan> node) { node.height = 1 + Math.max(nodeHeight(node.left), nodeHeight(node.right)); }
    private int balanceFactor(TreeNode<Putusan> node) { return node == null ? 0 : nodeHeight(node.left) - nodeHeight(node.right); }

    private TreeNode<Putusan> rotateRight(TreeNode<Putusan> y) {
        TreeNode<Putusan> x = y.left, t2 = x.right;
        x.right = y; y.left = t2;
        updateHeight(y); updateHeight(x);
        return x;
    }

    private TreeNode<Putusan> rotateLeft(TreeNode<Putusan> x) {
        TreeNode<Putusan> y = x.right, t2 = y.left;
        y.left = x; x.right = t2;
        updateHeight(x); updateHeight(y);
        return y;
    }

    private TreeNode<Putusan> rebalance(TreeNode<Putusan> node) {
        updateHeight(node);
        int bf = balanceFactor(node);
        if (bf > 1) {
            if (balanceFactor(node.left) < 0) { lrRotations++; node.left = rotateLeft(node.left); return rotateRight(node); }
            llRotations++; return rotateRight(node);
        }
        if (bf < -1) {
            if (balanceFactor(node.right) > 0) { rlRotations++; node.right = rotateRight(node.right); return rotateLeft(node); }
            rrRotations++; return rotateLeft(node);
        }
        return node;
    }

    public boolean insert(Putusan putusan) {
        if (putusan == null) return false;
        boolean[] inserted = {false};
        root = insertRec(root, putusan, inserted);
        if (inserted[0]) size++;
        return inserted[0];
    }

    private TreeNode<Putusan> insertRec(TreeNode<Putusan> node, Putusan data, boolean[] inserted) {
        if (node == null) { inserted[0] = true; return new TreeNode<>(data); }
        totalComparisons++;
        int cmp = comparator.compare(data, node.data);
        if (cmp < 0) node.left = insertRec(node.left, data, inserted);
        else if (cmp > 0) node.right = insertRec(node.right, data, inserted);
        else return node;
        return rebalance(node);
    }

    public boolean delete(Putusan target) {
        if (target == null || root == null) return false;
        boolean[] deleted = {false};
        root = deleteRec(root, target, deleted);
        if (deleted[0]) size--;
        return deleted[0];
    }

    private TreeNode<Putusan> deleteRec(TreeNode<Putusan> node, Putusan target, boolean[] deleted) {
        if (node == null) return null;
        totalComparisons++;
        int cmp = comparator.compare(target, node.data);
        if (cmp < 0) node.left = deleteRec(node.left, target, deleted);
        else if (cmp > 0) node.right = deleteRec(node.right, target, deleted);
        else {
            deleted[0] = true;
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            TreeNode<Putusan> succ = node.right;
            while (succ.left != null) succ = succ.left;
            node.data = succ.data;
            node.right = deleteRec(node.right, succ.data, new boolean[]{false});
        }
        return rebalance(node);
    }

    public SearchResult<Putusan> search(Putusan key) {
        CustomArrayList<String> path = new CustomArrayList<>();
        TreeNode<Putusan> curr = root;
        int steps = 0;
        while (curr != null) {
            steps++;
            totalComparisons++;
            path.add(curr.data.getCaseId());
            int cmp = comparator.compare(key, curr.data);
            if (cmp == 0) return new SearchResult<>(true, curr.data, steps, path);
            else if (cmp < 0) curr = curr.left;
            else curr = curr.right;
        }
        return new SearchResult<>(false, null, steps, path);
    }

    public CustomArrayList<Putusan> rangeSearchByVonis(int minVonis, int maxVonis) {
        CustomArrayList<Putusan> result = new CustomArrayList<>();
        rangeSearchRec(root, minVonis, maxVonis, result);
        return result;
    }

    private void rangeSearchRec(TreeNode<Putusan> node, int minVonis, int maxVonis, CustomArrayList<Putusan> res) {
        if (node == null) return;
        int v = node.data.getVonisBulan();
        if (v >= minVonis) rangeSearchRec(node.left, minVonis, maxVonis, res);
        if (v >= minVonis && v <= maxVonis) res.add(node.data);
        if (v <= maxVonis) rangeSearchRec(node.right, minVonis, maxVonis, res);
    }

    public CustomArrayList<Putusan> preorder() { CustomArrayList<Putusan> r = new CustomArrayList<>(); preorderRec(root, r); return r; }
    private void preorderRec(TreeNode<Putusan> n, CustomArrayList<Putusan> r) { if (n == null) return; r.add(n.data); preorderRec(n.left, r); preorderRec(n.right, r); }

    public CustomArrayList<Putusan> inorder() { CustomArrayList<Putusan> r = new CustomArrayList<>(); inorderRec(root, r); return r; }
    private void inorderRec(TreeNode<Putusan> n, CustomArrayList<Putusan> r) { if (n == null) return; inorderRec(n.left, r); r.add(n.data); inorderRec(n.right, r); }

    public CustomArrayList<Putusan> postorder() { CustomArrayList<Putusan> r = new CustomArrayList<>(); postorderRec(root, r); return r; }
    private void postorderRec(TreeNode<Putusan> n, CustomArrayList<Putusan> r) { if (n == null) return; postorderRec(n.left, r); postorderRec(n.right, r); r.add(n.data); }

    public CustomArrayList<Putusan> levelOrder() {
        CustomArrayList<Putusan> res = new CustomArrayList<>();
        if (root == null) return res;
        CustomQueue<TreeNode<Putusan>> q = new CustomQueue<>();
        q.enqueue(root);
        while (!q.isEmpty()) {
            TreeNode<Putusan> c = q.dequeue();
            res.add(c.data);
            if (c.left != null) q.enqueue(c.left);
            if (c.right != null) q.enqueue(c.right);
        }
        return res;
    }

    public int height() { return nodeHeight(root); }
    public int size() { return size; }
    public long getTotalComparisons() { return totalComparisons; }
    public int getTotalRotations() { return llRotations + rrRotations + lrRotations + rlRotations; }
    public String getRotationSummary() {
        return String.format("Total=%d (LL=%d, RR=%d, LR=%d, RL=%d)",
                getTotalRotations(), llRotations, rrRotations, lrRotations, rlRotations);
    }

    public boolean validateInvariant() {
        CustomArrayList<Putusan> in = inorder();
        if (in.size() != size) return false;
        for (int i = 1; i < in.size(); i++) {
            if (comparator.compare(in.get(i - 1), in.get(i)) >= 0) return false;
        }
        return checkBalanceAndHeight(root) != -1;
    }

    private int checkBalanceAndHeight(TreeNode<Putusan> node) {
        if (node == null) return 0;
        int lh = checkBalanceAndHeight(node.left);
        int rh = checkBalanceAndHeight(node.right);
        if (lh == -1 || rh == -1 || Math.abs(lh - rh) > 1) return -1;
        int exp = 1 + Math.max(lh, rh);
        return node.height == exp ? exp : -1;
    }
}
