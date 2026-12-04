class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        
        Deque<Integer> stack = new ArrayDeque<>();
        
        int [] result = new int[nums1.length];

        HashMap<Integer, Integer> map = new HashMap<>();

        Arrays.fill(result, -1);

        for(int i=0; i<nums2.length; i++){

            while(!stack.isEmpty() && nums2[i] > stack.peek()){

                map.put(stack.pop(),nums2[i]);
            }

            stack.push(nums2[i]);
        }

        for(int i=0; i < nums1.length; i++){
            if(map.containsKey(nums1[i])){
                 result[i] = map.get(nums1[i]);
            }
        }

        return result;
    }
}