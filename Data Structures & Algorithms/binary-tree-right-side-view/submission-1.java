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
    public List<Integer> rightSideView(TreeNode root) {
        int[] depthArr = new int[102];
        Arrays.fill(depthArr, -101);
        help(root, depthArr, 0);
        List<Integer> ans = new ArrayList<>();
        for(Integer e: depthArr)
        {
            if(e != -101)
                ans.add(e);
        }
        return ans;
    }

    public void help(TreeNode root, int[] depthArr, int d)
    {
        if(root == null)
          return;
        depthArr[d] = root.val;
        help(root.left, depthArr, d+1);
        help(root.right, depthArr, d+1);
    }
}
