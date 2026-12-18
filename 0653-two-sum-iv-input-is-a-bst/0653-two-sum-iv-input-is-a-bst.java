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
    public boolean recursion(TreeNode root,int k,HashSet<Integer> hs){
      if(root==null) return false;
      int ele=k-root.val;
      if(hs.contains(ele)) return true;
      hs.add(root.val);
      return recursion(root.left,k,hs) || recursion(root.right,k,hs);
    }
    public boolean findTarget(TreeNode root, int k) {
    HashSet<Integer> hs=new HashSet<>();
    return recursion(root,k,hs);
    }
}