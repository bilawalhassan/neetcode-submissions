class MedianFinder {

    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;
    int counter =0;

    public MedianFinder() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>(
           (a,b) -> Integer.compare(b,a)
        );
    }
    
    public void addNum(int num) {

        counter++;


    // Step 1: Insert into the appropriate heap
    if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
        maxHeap.offer(num);
    } else {
        minHeap.offer(num);
    }

    // Step 2: Balance the heaps
    if (maxHeap.size() > minHeap.size() + 1) {
        minHeap.offer(maxHeap.poll());
    } else if (minHeap.size() > maxHeap.size()) {
        maxHeap.offer(minHeap.poll());
    }
    
    }
    
    public double findMedian() {

        if(counter % 2 == 1)
            return (double) maxHeap.peek();
        else
            return ((double) maxHeap.peek() + minHeap.peek()) / 2;
    }
}
