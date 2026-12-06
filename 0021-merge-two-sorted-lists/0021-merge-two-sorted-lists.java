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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode list3=null,temp=null;
        while(list1!=null&&list2!=null){
            if(list1.val<=list2.val){
                 if(list3==null){
                    list3=list1;
                    temp=list3;
                 }
                 else{
                    temp.next=list1;
                 temp=list1;

                 }
                 
                 list1=list1.next;
            }
            else{
                if(list3==null){
                    list3=list2;
                    temp=list2;
                }
                else{
                     temp.next=list2;
                temp=list2;

                }
               
                list2=list2.next;
            }

        }

          if(list1!=null){
            if(list3==null){
                list3=list1;
                temp=list1;
            }
            else{
                temp.next=list1;
                temp=list1;
            }
            list1=list1.next;
          }
            if(list2!=null){
                if(list3==null){
                list3=list2;
                temp=list2;
                }
                else{
                temp.next=list2;
                temp=list2;
                }
                list2=list2.next;
            }
        return list3;
        
    }
}