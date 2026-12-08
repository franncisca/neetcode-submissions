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
    public boolean isValidBST(TreeNode root) {
        //review 2
        //S O(1)
        //T O(n)
        int left = Integer.MIN_VALUE;
        int right = Integer.MAX_VALUE;
        return traverseDFS(left, right, root);
    }

    private boolean traverseDFS(int left, int right, TreeNode node) {
            if (node == null) {
                return true;
            }
            if (node.val <= left || node.val >= right) {
                return false;
            }
            return traverseDFS(left, node.val, node.left) &&            traverseDFS(node.val, right, node.right);
    }
}
