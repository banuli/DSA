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
    public boolean isPalindrome(ListNode head) {

        // base case if only one value in th Linked list
        if(head == null || head.next == null) return true;

        // if there is only 2 values in the linked list
        if(head.next.next == null){
            if(head.val == head.next.val){
                return true;
            }else{
                return false;
            }
        }
        // get the fast and the slow pointer to get the mid of the array
        ListNode slow = head;
        ListNode fast = head.next.next;
        

        while(fast !=null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        // now break the link
        fast = slow.next;
        slow.next = null;
        ListNode prev = null;

        // reverse the fast part
        while(fast != null){
            ListNode temp = fast.next;
            fast.next = prev;
            prev = fast;
            fast = temp;
        }

        while(head != null && prev != null){
            if(head.val != prev.val){
                return false;
            }
            head = head.next;
            prev = prev.next;
        }
        return true;
    }
}