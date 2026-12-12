class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
    PriorityQueue<ListNode> pq = new PriorityQueue<>(
    (a, b) -> Integer.compare(a.val, b.val)
   );
    for(ListNode node : lists) {
        if(node != null) {
            pq.add(node);
        }
      }
    ListNode dummy = new ListNode(0); 
    ListNode curr = dummy; 

    while(!pq.isEmpty()) {
        ListNode heapNode = pq.poll();
        curr.next = heapNode;
        curr = curr.next; 

        if(heapNode.next != null) {
            pq.add(heapNode.next);
        }
     }
    return dummy.next;
   }
}