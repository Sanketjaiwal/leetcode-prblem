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
        if(head==null) return null;
        ListNode current=head;
        ListNode second=head.next;
        while(second!=null){
            if(current.val!=second.val){
                current.next=second;
                current=current.next;
        
            }
          
                second=second.next;
        }

        current.next=null;
        return head;
    }
}