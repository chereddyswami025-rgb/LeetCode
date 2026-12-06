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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int cnt=0,d,i=1;
        ListNode temp=head,temp2=head,prev;
       

        while(temp!=null){
            temp=temp.next;
            cnt++;
        }
          

        d=cnt-n+1;
        if(d==1){
            return head.next;
        }
        prev=null;
        while(i<d){
            prev=temp2;
            temp2=temp2.next;
            i++;
        }
        prev.next=temp2.next;
        return head;
        
    }
}