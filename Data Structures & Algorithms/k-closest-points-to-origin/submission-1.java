class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) ->{

                long distance1 =  (long) a[0] * a[0] + a[1] * a[1];

                long distance2 = (long) b[0] * b[0] + b[1] * b[1];

                return Long.compare(distance2, distance1);


        });

        for (int[] point: points){
            maxHeap.offer(point);

            if(maxHeap.size() > k)
                maxHeap.poll();
        }

        int size = maxHeap.size();

        int[][] answer = new int[size][2];

        for (int i = 0; i < size; i++) {
             answer[i] = maxHeap.poll();
        }

    
        return answer;
    }
}
