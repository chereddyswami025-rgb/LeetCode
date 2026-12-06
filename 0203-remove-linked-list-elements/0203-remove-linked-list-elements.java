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
    public ListNode removeElements(ListNode head, int val) {
        List<Integer> list = new ArrayList<>();
        ListNode temp = head;
        while (temp != null) {
            list.add(temp.val);
            temp = temp.next;
        }
        list.removeIf(x -> x == val);
        ListNode head2 = null;
        for (int i = 0; i < list.size(); i++) {
            ListNode newnode = new ListNode(list.get(i));
            if (head2 == null) {
                head2 = newnode;
                temp = newnode;
            } else {
                temp.next = newnode;
                temp = newnode;

            }

        }
        return head2;

    }
}