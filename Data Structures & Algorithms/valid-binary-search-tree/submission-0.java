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
        int leftR = Integer.MIN_VALUE;
        int rightR = Integer.MAX_VALUE;
        return help(leftR, rightR, root);
    }

    public boolean help(int leftR, int rightR, TreeNode root)
    {
        if(root == null)
        {
            return true;
        }
        if(!(root.val > leftR && root.val < rightR))
            return false;
        boolean leftCheck = help(leftR, root.val, root.left);
        boolean rightCheck = help(root.val, rightR, root.right);
        return leftCheck && rightCheck;
    }
}
