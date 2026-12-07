/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    List<Integer> preorder(TreeNode pr, List<Integer> rl) {
        if (pr == null)
            return rl;

        rl.add(pr.val); // Root
        preorder(pr.left, rl);
        preorder(pr.right, rl);

        return rl;
    }

    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        res = preorder(root, res);
        return res;
    }
}