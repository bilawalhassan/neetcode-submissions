class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        Arrays.sort(nums);
        
        

        List<List<Integer>> result = new ArrayList<>();

        for(int i=0; i<nums.length -3; i++){

            if(i>0){
                if(nums[i]==nums[i-1])
                    continue;
            }

            int firstNum = nums[i];
           

            for(int j=i+1; j<nums.length -2; j++){

                    
                if(j > i+1 && nums[j]==nums[j-1])
                    continue;
                    
                    int secondNum = nums[j];
                    int left = j+1;
                    int right = nums.length-1;

                    while(left<right){

                            int thirdNum = nums[left];
                            int fourthNum = nums[right];

                            long sum = (long) firstNum + secondNum + thirdNum + fourthNum;

                        if(sum == target){
                            result.add(Arrays.asList(firstNum, secondNum, thirdNum, fourthNum));

                            left++;
                            right--;

                            while(left < right &&nums[left]==nums[left-1])
                                left++;
                            while(left < right &&nums[right]==nums[right+1])
                                right--;
                        }
                        else if(sum < target)
                            left++;
                        else
                            right--;

                    }

                    
                    

            }

           
        }

        return result;
    }
}