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
        TreeMap<Integer, Integer> map = new TreeMap<>();
        help(root, map, 0);
        List<Integer> ans = new ArrayList<>();
        for(Integer e: map.keySet())
        {
            ans.add(map.get(e));
        }
        return ans;
    }

    public void help(TreeNode root, TreeMap<Integer, Integer> map, int d)
    {
        if(root == null)
          return;
        map.put(d, root.val);
        help(root.left, map, d+1);
        help(root.right, map, d+1);
    }
}
