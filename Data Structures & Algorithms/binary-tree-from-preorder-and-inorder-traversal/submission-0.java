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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < inorder.length; i++)
        {
            map.put(inorder[i], i);
        }
        int[] rootIndex = new int[1];
        rootIndex[0] = 0;
        return build(rootIndex, 0, inorder.length-1, preorder, inorder, map);

    }

    public TreeNode build(int[] rootIndex, int inStart, int inEnd, int[] preorder, int[] inorder, HashMap<Integer, Integer> map)
    {
        if(inStart > inEnd)
        {
            return null;
        }
        int inorderIndex = map.get(preorder[rootIndex[0]]);
        TreeNode root = new TreeNode(preorder[rootIndex[0]]);
        rootIndex[0]++;
        root.left = build(rootIndex, inStart, inorderIndex-1, preorder, inorder, map);
        root.right = build(rootIndex, inorderIndex+1, inEnd, preorder, inorder, map);
        return root;
    }
}
