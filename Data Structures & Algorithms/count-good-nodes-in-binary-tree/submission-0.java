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
 *     
 * }
 */

class Solution {
    public int goodNodes(TreeNode root) {
        int[] ans = new int[1];
        help(root, -101, ans);
        return ans[0];
    }

    public void help(TreeNode root, int max, int[] ans)
    {
        if(root == null)
            return ;
        if(root.val >= max)
        {
            ans[0]++;
            max = root.val;
        }
        help(root.left, max, ans);
        help(root.right, max, ans);
    }
}
