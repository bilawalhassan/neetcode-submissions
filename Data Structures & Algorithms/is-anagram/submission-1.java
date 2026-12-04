class Solution {
    public boolean isAnagram(String s, String t) {

        char[] chars = s.toCharArray();
        char[] chars2 = t.toCharArray();

        Arrays.sort(chars);
        Arrays.sort(chars2);

        if(s.length() == t.length() ){

            for(int i=0; i<s.length(); i++){
                    if(chars[i]!=chars2[i])
                        return false;
            }
        }
        else
            return false;

        return true;
        
    }
}
