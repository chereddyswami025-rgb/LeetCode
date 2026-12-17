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
    public List<Integer> postorderTraversal(TreeNode root) {
        Stack<TreeNode> st=new Stack<>();
        ArrayList<Integer> list=new ArrayList<>();
        TreeNode curr=root;
        if(root==null){
            return list;
        }
        curr=root;
        st.push(curr);
        while(!st.empty()){
            curr=st.peek();
            if(curr.left==null&&curr.right==null){
                curr=st.pop();
                list.add(curr.val);
            }
            if(curr.right!=null){
                st.push(curr.right);
                curr.right=null;
            }
            if(curr.left!=null){
                st.push(curr.left);
                curr.left=null;
            }
        }
        return list;
    }
}