class KthLargest {

      PriorityQueue<Integer> minHeap = new PriorityQueue<>();
      int maxSize = 0;

    public KthLargest(int k, int[] nums) {
      
        maxSize = k;
        for (int num: nums){
            minHeap.offer(num);

            if(minHeap.size() > k)
                minHeap.poll();
        }
    }
    
    public int add(int val) {
        
        minHeap.offer(val);

        while(minHeap.size() > maxSize)
                minHeap.poll();
        
        return minHeap.peek();
    }
}
