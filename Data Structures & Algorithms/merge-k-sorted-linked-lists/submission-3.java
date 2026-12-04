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

            PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a,b) ->  {

                return Integer.compare(a.val,b.val);
            });

            for(int i=0; i<lists.length; i++){
                if(lists[i] != null)
                 minHeap.offer(lists[i]);
            }

            ListNode result = new ListNode();
            ListNode tail = result;
            
            
            while(!minHeap.isEmpty()){

                ListNode node = minHeap.poll();
               
                tail.next = node;
                tail = tail.next;
        
                if(tail.next !=null){
                    minHeap.offer(tail.next);
                }
            }

            return result.next;


    }
}
