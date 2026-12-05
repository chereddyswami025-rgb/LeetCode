/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
  
public class Solution {
     static int Calculate(ListNode head){
   int cnt=0;
    while(head!=null){
        cnt++;
        head=head.next;
    }
    return cnt;

 }
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
      int  lenA=Calculate(headA);
     int  lenB=Calculate(headB);
while(lenA!=lenB){
     if(lenA>lenB){
            headA=headA.next;
            lenA--;

     }
     else if(lenA<lenB){
        headB=headB.next;
        lenB--;
     }
}
while(headA!=null&&headB!=null){
    if(headA==headB){
        return headA;
    }
    headA=headA.next;
    headB=headB.next;
}
        return null;
    }
}