class Solution {

    public int characterReplacement(String s, int k) {

        int longestSize =0;
        int left =0;
        int maxSubStringFrequency = 0;

        int [] charCount = new int[26];

        for(int right =0; right<s.length(); right++){

            int index = s.charAt(right) - 'A';
            charCount[index]++;

            maxSubStringFrequency = Math.max(maxSubStringFrequency, charCount[index]);

            while((right-left+1) > maxSubStringFrequency + k ){
                    index = s.charAt(left) - 'A';
                    charCount[index]--;
                    left++;
                    
            }

            longestSize = Math.max(longestSize, (right-left+1));


        }

        return longestSize;
    }
}
