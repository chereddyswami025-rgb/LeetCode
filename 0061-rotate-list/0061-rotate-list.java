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
    public ListNode rotateRight(ListNode head, int k) {
        ListNode temp=head,head2=null;
        List<Integer> list=new ArrayList<>();
        while(temp!=null){
            list.add(temp.val);
            temp=temp.next;
        }
        Collections.rotate(list,k);
        for(int num:list){
            ListNode newnode=new ListNode(num);
            if(head2==null){
                head2=newnode;
                temp=newnode;
            }
           else{
             temp.next=newnode;
            temp=newnode;
           }
        }
        return head2;
    }
}   