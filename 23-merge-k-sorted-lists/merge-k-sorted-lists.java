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
    public ListNode mergeKLists(ListNode[] lists) {

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        int n = lists.length;

        PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b)->(a.val-b.val));
        for(int i=0;i<n;i++){
            if(lists[i] != null){
                pq.add(lists[i]);
            }
        }

        while(pq.size() > 0){
            ListNode p = pq.poll();
            temp.next = p;
            temp=temp.next;

            if(p.next != null){
                p=p.next;
                pq.add(p);
            }
        }

        return dummy.next;
    }
}