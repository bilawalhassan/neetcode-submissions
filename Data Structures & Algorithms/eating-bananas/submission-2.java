class Solution {
    public int minEatingSpeed(int[] piles, int h) {
    
        int l = 1;
        int r = Arrays.stream(piles).max().getAsInt();
        int minBananas = r;

        while (l <= r) {
            int k = (l + r) / 2;

            long totalTime = 0;
            for (int p : piles) {
                totalTime += Math.ceil((double) p / k);
            }
            if (totalTime <= h) {
                minBananas = k;
                r = k - 1;
            } else {
                l = k + 1;
            }
        }

        return minBananas;
    }

    
}

