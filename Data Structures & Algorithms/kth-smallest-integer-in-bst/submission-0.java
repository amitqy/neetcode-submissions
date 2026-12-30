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
    int ans = -1;
    public int kthSmallest(TreeNode root, int k) {
        int[] sm = new int[1];
        sm[0] = k;
        help(root, sm);
        return ans;
    }

    public void help(TreeNode root, int[] sm)
    {
        if(root == null)
            return;
        help(root.left, sm);
        sm[0]--;
        if(sm[0] == 0)
        {
            ans = root.val;
        }
        help(root.right, sm);
    }
}
