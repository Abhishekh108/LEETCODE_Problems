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
    public ListNode reverse(ListNode head) {
        if(head==null || head.next==null) return head;
        ListNode prev= null;
        ListNode curr= head; 
        ListNode next= curr.next;
        while(curr !=null && curr.next!=null){
            curr.next= prev;
            prev= curr;
            curr=next;
            next= next.next;
        }
        curr.next= prev;
        return curr;
    }
    public int pairSum(ListNode head) {
        //dividing the linked list into 2 part 
        ListNode slow=head;
        ListNode fast= head.next;
        while(fast.next != null && fast.next.next != null){
            slow=slow.next;
           fast= fast.next.next;
        } // 2 4 6 7 3 2
        //       s     f
        ListNode head2= slow.next;
        slow.next=null;

        head2=reverse(head2);

        //2 4 6
        //2 3 6
        int max=Integer.MIN_VALUE;
        ListNode temp1= head;
        ListNode temp2= head2;
        
        while( temp1!=null && temp2 !=null){
            max=Math.max((temp1.val+temp2.val),max);
            temp1=temp1.next;
            temp2=temp2.next;
        }
        return max;


        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna