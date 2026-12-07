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
    public ListNode deleteDuplicates(ListNode head) {
      LinkedHashMap<Integer,Integer> hm=new LinkedHashMap<>();
        ListNode temp=head,head2=null;
        while(temp!=null){
            if(hm.containsKey(temp.val)){
            int ex_val=hm.get(temp.val) ;
             hm.put(temp.val,ex_val+1);
            }
            else{
                hm.put(temp.val,1);
            }
            temp=temp.next;
        }

hm.keySet().removeIf(key -> hm.get(key) > 1);    
       
        for(int key:hm.keySet()){
            ListNode newnode=new ListNode(key);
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