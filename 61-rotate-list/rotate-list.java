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
        if(head==null || head.next==null || k==0)
            return head;
        int n=0;
        ListNode temp=head;
        while(temp!=null)
        {
            n++;
            temp=temp.next;
        }
        k=k%n;
        if(k==0)
            return head;
        ListNode slow=head;
        ListNode fast=head;
        while(k>0)
        {
            fast=fast.next;
            k--;
        }
        while(fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next;
        }
        temp=slow.next;
        slow.next=null;
        ListNode res=temp;
        while(temp!=null && temp.next!=null)
            temp=temp.next;
        temp.next=head;
        return res;
    }
}