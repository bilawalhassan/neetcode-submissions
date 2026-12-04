
class Solution {

    public ListNode mergeKLists(ListNode[] lists) {

        PriorityQueue<ListNode> minHeap =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(a.val, b.val)
            );

        // Step 1: Insert the head of each linked list
        for (ListNode head : lists) {
            if (head != null) {
                minHeap.offer(head);
            }
        }

        // Step 2: Create the result linked list
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        // Step 3: Merge nodes in ascending order
        while (!minHeap.isEmpty()) {

            ListNode smallest = minHeap.poll();

            // Save the smallest node in the result
            tail.next = smallest;
            tail = tail.next;

            // Insert the next node from the same list
            if (smallest.next != null) {
                minHeap.offer(smallest.next);
            }
        }

        return dummy.next;
    }
}
