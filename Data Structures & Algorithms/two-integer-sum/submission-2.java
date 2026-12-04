class Solution {
    public int[] twoSum(int[] nums, int target) {

            //store all the indices in a HashMap
            Map<Integer,Integer> map = new HashMap<>();

            for(int i=0; i<nums.length; i++){
                map.put(nums[i],i);
            }

            for(int i=0; i<nums.length; i++){
                
                int difference = target - nums[i];

                if(map.containsKey(difference) && i !=map.get(difference)){
                    return new int[]{i,map.get(difference)};
                }
            }

            return new int []{-1,-1};

            
    }
}
