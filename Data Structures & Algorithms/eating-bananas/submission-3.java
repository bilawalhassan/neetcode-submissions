class Solution {
    public int minEatingSpeed(int[] piles, int h) {
    
        int left = 1;

        int right = Arrays.stream(piles).max().getAsInt();

        int minimumBananas = Integer.MAX_VALUE;


        while(left <= right){

                int currentBananas = left + (right-left)/2;
                long hours = 0;

                for(int pile: piles){

                      hours += (long) Math.ceil((double)pile /  currentBananas);
                }

                if(hours <= h){
                    minimumBananas = Math.min(minimumBananas,currentBananas);
                    right = currentBananas -1;
                }
                else{
                    left = currentBananas +1;
                }


        }

        return minimumBananas;
    }

    
}

