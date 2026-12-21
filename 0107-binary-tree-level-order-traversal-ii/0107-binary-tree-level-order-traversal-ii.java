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
class pair{
    TreeNode node;
    int level;
    pair(TreeNode node,int level){
        this.node=node;
        this.level=level;
    }
}
class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
    List<List<Integer>> ans=new ArrayList<>();
    if(root==null) return ans;
    Queue<pair> que=new LinkedList<>();
    que.add(new pair(root,0));
    int currentlevel=0;
    List<Integer> innerans=new ArrayList<>();
    while(!que.isEmpty()){
        pair p=que.remove();
        TreeNode node=p.node;int level=p.level;
        if(currentlevel!=level){
            ans.add(0,List.copyOf(innerans));
            innerans.clear();
            currentlevel++;
        }
        innerans.add(node.val);
        if(node.left!=null) que.add(new pair(node.left,level+1));
        if(node.right!=null) que.add(new pair(node.right,level+1));
    }
    ans.add(0,List.copyOf(innerans));
    return ans;
    
    }
}