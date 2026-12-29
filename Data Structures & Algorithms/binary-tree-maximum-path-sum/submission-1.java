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
    int max = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        help(root);
        return max;
    }
    /**
    When i return, root + best path sum from when split either left or right
    When finding max, include left sum + right sum + root val, i dont return that value
    because that does not include the split 
    **/
    public int help(TreeNode root)
    {
        if(root == null)
            return 0;
        int ls = help(root.left);
        int rs = help(root.right);
        
        if(ls < 0)
            ls = 0;
        if (rs< 0)
            rs = 0;
        max = Math.max(max, (root.val + ls + rs));
        return root.val + Math.max(ls, rs);

    }

}
