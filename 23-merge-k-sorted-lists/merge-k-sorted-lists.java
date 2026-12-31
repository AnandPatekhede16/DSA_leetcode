class Solution {
    public ListNode mergeKLists(ListNode[] lists) {

        // Create Min Heap
        PriorityQueue<Integer> minHeap =
            new PriorityQueue<>();

        // Insert all elements into Min Heap
        for (ListNode list : lists) {
            while (list != null) {
                minHeap.add(list.val);
                list = list.next;
            }
        }

        // Create dummy node and merge pointer
        ListNode dummy = new ListNode(1);
        ListNode merge = dummy;

        // Remove smallest element and create new nodes
        while (!minHeap.isEmpty()) {

            merge.next =
                new ListNode(minHeap.remove());

            merge = merge.next;
        }

        // Return actual merged linked list
        return dummy.next;
    }
}