package com.umm.strudat.tree;

import com.umm.strudat.model.Putusan;
import com.umm.strudat.model.PutusanComparators;
import com.umm.strudat.structures.CustomArrayList;
import com.umm.strudat.structures.CustomQueue;
import java.util.Comparator;

public class PutusanBST {
    private TreeNode<Putusan> root;
    private int size;
    private final Comparator<Putusan> comparator;
    private long totalComparisons;

    public PutusanBST() { this(PutusanComparators.BY_VONIS_COMPOSITE); }
    public PutusanBST(Comparator<Putusan> comparator) { this.comparator = comparator; }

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
        return node;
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
        return node;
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

    public int height() { return computeHeight(root); }
    private int computeHeight(TreeNode<Putusan> n) { return n == null ? 0 : 1 + Math.max(computeHeight(n.left), computeHeight(n.right)); }
    public int size() { return size; }
    public long getTotalComparisons() { return totalComparisons; }

    public boolean validateInvariant() {
        CustomArrayList<Putusan> in = inorder();
        if (in.size() != size) return false;
        for (int i = 1; i < in.size(); i++) {
            if (comparator.compare(in.get(i - 1), in.get(i)) >= 0) return false;
        }
        return true;
    }
}
