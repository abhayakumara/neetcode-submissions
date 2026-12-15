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
    int globalDia = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return globalDia;
    }

    private int height(TreeNode node) {
        if(node == null) return 0;

        int l = height(node.left);
        int r = height(node.right);

        int localDia = l + r;
        globalDia = Math.max(globalDia, localDia);

        return Math.max(l, r) + 1;
    }
}
