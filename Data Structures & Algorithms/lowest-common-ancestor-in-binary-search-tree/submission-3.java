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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        /**
        Solution is about search p and q. 
        If the root is either p or q, its ans
        If we get a non null from left from right, that means both p and q are present on 
        left of that root, so that root is ans. And vice versa
        If we get a non null from left and non null from right, that means root is lca
        **/
        if(root == null) return root;
        if(root == p || root == q) return root;
        if(root.val > p.val && root.val < q.val) return root;
        if(root.val > q.val && root.val < p.val) return root;
        TreeNode left = null, right = null;
        if(p.val > root.val && q.val > root.val)
        {
           left = lowestCommonAncestor(root.right, p, q);
        }
        else
        {
            right = lowestCommonAncestor(root.left, p, q);
        }
        if(left != null && right != null) return root;
        else if(right != null) return right;
        else return left;
    }
}
