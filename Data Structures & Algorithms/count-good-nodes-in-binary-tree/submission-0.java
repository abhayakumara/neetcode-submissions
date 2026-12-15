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
    int maxSeenSoFar = Integer.MIN_VALUE;
    int[] ans = {0};
    public int goodNodes(TreeNode root) {
        helper(root, maxSeenSoFar);
        return ans[0];
    }

    private void helper(TreeNode node, int maxSeenSoFar) {
        if(node == null) return;


        if(node.val >= maxSeenSoFar) {
            ans[0]++;
        }
        maxSeenSoFar = Math.max(maxSeenSoFar, node.val);
        helper(node.left, maxSeenSoFar);
        helper(node.right, maxSeenSoFar);
        // maxSeenSoFar = node.val;
    }
}
