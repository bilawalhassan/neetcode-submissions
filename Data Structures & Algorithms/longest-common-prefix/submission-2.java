class Solution {
    public String longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0) {
            return "";
        }
        
        int minIndex = -1;

        for (int i = 0; i < strs.length; i++) {
            if (minIndex == -1 ||
                strs[i].length() < strs[minIndex].length()) {
                minIndex = i;
            }
        }

        StringBuilder result = new StringBuilder();

        String temp = strs[minIndex];

        for(int i=0; i<temp.length(); i++){

            char ch = temp.charAt(i);
            int counter = 0;

            for(int j=0; j <strs.length; j++){

                    if(strs[j].charAt(i) != ch)
                            return result.toString();
                        
            }

            result.append(ch);
        }

        return result.toString();
    }
}