class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        int [] result = new int[nums.length - k + 1];

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]); 

        int index = 0;

        for (int i=0; i<n; i++){

            maxHeap.offer(new int[]{nums[i],i});

            if(i>=k-1){

                    while(maxHeap.peek()[1] <= i-k){
                            maxHeap.poll();
                    }

                result[index++] = maxHeap.peek()[0];

            }
        }

        return result;
      

            
        }
        
}

