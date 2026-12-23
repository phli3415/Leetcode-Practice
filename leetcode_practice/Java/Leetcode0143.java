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
    public void reorderList(ListNode head) {
        Stack<ListNode> stack = new Stack<>();
        ListNode cur = head;
        while(cur != null){
            stack.add(cur);
            cur=cur.next;
        }
        ListNode dummy = new ListNode();
        ListNode prev = dummy; 
        dummy.next=head;
        cur = head;
        int n =stack.size();
        for (int i = n/2; i>0;i--){
            ListNode node = stack.pop();
            node.next = cur.next;
            cur.next = node;
            prev = prev.next.next;
            cur = cur.next.next;
        }
        if (n % 2 ==0){
            prev.next = null;
        }
        else{
            cur.next = null;
        }
    }
}