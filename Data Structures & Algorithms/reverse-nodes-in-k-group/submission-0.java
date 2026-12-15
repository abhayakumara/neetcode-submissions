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
    public ListNode reverseKGroup(ListNode head, int k) {
        // need 4 pointers to make sure i reverse and attach back
        ListNode dummyHead = new ListNode(-1);
        dummyHead.next = head;
        ListNode temp = dummyHead;

        while(temp != null) {
            ListNode first = temp, last = temp;
            for(int i=0; i<k; i++) {
                last = last.next;
                if(last == null) return dummyHead.next;
            }

            ListNode groupHead = first.next;
            first.next = null;
            ListNode groupTail = last;
            ListNode next = last.next;
            last.next = null;


            ListNode revHead = rev(groupHead);
            first.next = revHead;

            ListNode prevHead = null;
            while(revHead != null) {
                prevHead = revHead;
                revHead = revHead.next;
            }

            prevHead.next = next;
            temp = prevHead;
        }
        return dummyHead.next;
    }

    private ListNode rev(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode cur = head, prev = null, next = head.next;

        while(cur != null) {
            cur.next = prev;
            prev = cur;
            cur = next;
            if(next != null) {
                next = next.next;
            }
        }
        return prev;
    }
}
