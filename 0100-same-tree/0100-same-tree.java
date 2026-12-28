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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Stack<TreeNode> st1=new Stack<>();
        Stack<TreeNode> st2=new Stack<>();
        TreeNode curr1=null,curr2=null;
        if(p==null&&q==null){
            return true;
        }
        if(p==null&&q!=null||(p!=null&&q==null)){
            return false;
        }
        st1.push(p);
        st2.push(q);
        while(!st1.empty()&&!st2.empty()){
            curr1=st1.pop();
            curr2=st2.pop();
            if(curr1.val!=curr2.val||(curr1.left==null&&curr2.left!=null)||(curr1.left!=null&&curr2.left==null)||
            (curr1.right==null&&curr2.right!=null)||(curr1.right!=null&&curr2.right==null)){
                return false;
            }
            if(curr1.right!=null&&curr2.right!=null){
                st1.push(curr1.right);
                st2.push(curr2.right);
            }
           if(curr1.left!=null&&curr2.left!=null){
                st1.push(curr1.left);
                st2.push(curr2.left);
            }

        }
        return true;



        
        
        
    }
}