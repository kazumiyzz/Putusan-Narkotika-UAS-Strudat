package com.umm.strudat.tree;

import com.umm.strudat.model.Putusan;
import com.umm.strudat.structures.CustomArrayList;
import com.umm.strudat.structures.CustomHashMap;
import com.umm.strudat.structures.CustomQueue;

public class PutusanBinaryTree {
    private TreeNode<Putusan> root;
    private int size;

    public boolean insert(Putusan putusan) {
        if (putusan == null) return false;
        if (searchByCaseId(putusan.getCaseId()).isFound()) return false;
        TreeNode<Putusan> newNode = new TreeNode<>(putusan);
        if (root == null) { root = newNode; size = 1; return true; }
        CustomQueue<TreeNode<Putusan>> queue = new CustomQueue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            TreeNode<Putusan> curr = queue.dequeue();
            if (curr.left == null) { curr.left = newNode; size++; return true; }
            else queue.enqueue(curr.left);
            if (curr.right == null) { curr.right = newNode; size++; return true; }
            else queue.enqueue(curr.right);
        }
        return false;
    }

    public boolean deleteByCaseId(String caseId) {
        if (root == null || caseId == null) return false;
        if (root.left == null && root.right == null) {
            if (root.data.getCaseId().equals(caseId)) { root = null; size = 0; return true; }
            return false;
        }
        TreeNode<Putusan> targetNode = null, lastNode = null, parentOfLast = null;
        CustomQueue<TreeNode<Putusan>> queue = new CustomQueue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            TreeNode<Putusan> curr = queue.dequeue();
            if (curr.data.getCaseId().equals(caseId)) targetNode = curr;
            if (curr.left != null) { parentOfLast = curr; lastNode = curr.left; queue.enqueue(curr.left); }
            if (curr.right != null) { parentOfLast = curr; lastNode = curr.right; queue.enqueue(curr.right); }
        }
        if (targetNode == null) return false;
        targetNode.data = lastNode.data;
        if (parentOfLast.right == lastNode) parentOfLast.right = null;
        else parentOfLast.left = null;
        size--;
        return true;
    }

    public SearchResult<Putusan> searchByCaseId(String caseId) {
        CustomArrayList<String> path = new CustomArrayList<>();
        if (root == null || caseId == null) return new SearchResult<>(false, null, 0, path);
        int steps = 0;
        CustomQueue<TreeNode<Putusan>> queue = new CustomQueue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            TreeNode<Putusan> curr = queue.dequeue();
            steps++;
            path.add(curr.data.getCaseId());
            if (curr.data.getCaseId().equals(caseId)) return new SearchResult<>(true, curr.data, steps, path);
            if (curr.left != null) queue.enqueue(curr.left);
            if (curr.right != null) queue.enqueue(curr.right);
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

    public boolean validateInvariant() {
        CustomHashMap<String, Boolean> seen = new CustomHashMap<>();
        return countUnique(root, seen) == size;
    }

    private int countUnique(TreeNode<Putusan> n, CustomHashMap<String, Boolean> seen) {
        if (n == null) return 0;
        if (seen.containsKey(n.data.getCaseId())) return -1000000;
        seen.put(n.data.getCaseId(), Boolean.TRUE);
        return 1 + countUnique(n.left, seen) + countUnique(n.right, seen);
    }
}
