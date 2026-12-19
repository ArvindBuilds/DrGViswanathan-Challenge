/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // Base case: if we reach null, or find either p or q, return root
        if (root == null || root == p || root == q) {
            return root;
        }

        // Search in the left and right subtrees
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        // If both left and right returned a non-null node,
        // p and q were found in different subtrees -> root is their LCA
        if (left != null && right != null) {
            return root;
        }

        // Otherwise, return the non-null result (either both are in that subtree,
        // or one of them was found and the other is yet to be encountered)
        return (left != null) ? left : right;
    }
}