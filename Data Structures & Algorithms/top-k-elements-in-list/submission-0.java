class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> frequencies = new HashMap<>();

        for(int num: nums){
            frequencies.put(num, frequencies.getOrDefault(num, 0) + 1); 
        }

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = 
        new PriorityQueue<>((a,b) -> {

                return Integer.compare(a.getValue(),b.getValue());
        }); 


        for(Map.Entry<Integer, Integer> frequency: frequencies.entrySet()){
            
            minHeap.offer(frequency);
           
            if(minHeap.size() > k)
                minHeap.poll();
        }

        int [] result = new int[k];

        for(int i=0; i<k; i++){
            result[i] = minHeap.poll().getKey();
        }
        
        return result;
    }
}
