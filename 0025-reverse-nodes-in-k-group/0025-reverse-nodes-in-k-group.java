/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        Stack<ListNode> st=new Stack<>();
        ListNode temp=head,X=null,Y=head;
        while(temp!=null){
            for(int i=1;i<=k;i++){
                if(temp==null){
                    X.next=Y;
                    return head;
                }
                st.push(temp);
                temp=temp.next;
            }
            while(!st.empty()){
                if(X==null){
                    X=st.peek();
                    head=X;
                    
                }
                else{
                    X.next=st.peek();
                    X=X.next;  
                }
                st.pop();
            }
            Y=temp;
        }
        X.next=null;
        return head;
        
    }
}