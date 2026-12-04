class Solution {
    public int search(int[] nums, int target) {
        
        int right = nums.length -1; //
        int left = 0; // 

        while (left <= right){

            int mid = left + (right - left) / 2;

            if(nums[mid] == target)
                return mid;


                 if (nums[left] <= nums[mid]) {
                // LEFT half is sorted

                if (target >= nums[left] && target < nums[mid]/* target is within left half */) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }

            } else {
                // RIGHT half is sorted

                if (nums[mid] <= target && target <= nums[right]/* target is within right half */) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

        }

        return -1;
    }
}
