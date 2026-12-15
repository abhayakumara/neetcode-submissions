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
    Boolean ans = true;
    public boolean isBalanced(TreeNode root) {
        height(root);
        return ans;
    }

    private int height(TreeNode node) {
        if(node == null) return 0;

        int leftH = height(node.left);
        int rightH = height(node.right);

        if(Math.abs(leftH - rightH) > 1) {
            ans = false;
        }
        return 1 + Math.max(leftH, rightH);
    }
}
