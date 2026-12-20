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
    public List<List<Integer>> levelOrder(TreeNode root) {
    Queue<TreeNode> q = new ArrayDeque<>(); 
        ArrayList<List<Integer>> mlist=new ArrayList<>();
        if(root==null){
            return mlist;

        }
        TreeNode curr=root;
        q.offer(curr);
        while(!q.isEmpty()){
            ArrayList<Integer> clist=new ArrayList<>();
            int n=q.size();
            for(int i=0;i<n;i++){
                curr=q.poll();
                clist.add(curr.val);
            if(curr.left!=null){
                q.offer(curr.left);
            }
            if(curr.right!=null){
                q.offer(curr.right);

            }
           
            }
            mlist.add(clist);
            
        }
        return mlist;
        
    }
}