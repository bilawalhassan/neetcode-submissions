class Solution {
    public int totalFruit(int[] fruits) {

        int left =0;

        Map<Integer, Integer> map = new HashMap<>();

        int max = 0;

        for(int right =0; right< fruits.length; right++){

                int key = fruits[right];
                map.put(key,map.getOrDefault(key,0)+1);

                while(map.size() > 2){
                        key = fruits[left];
                        map.put(key,map.get(key)-1);
                        if(map.get(key) == 0)
                            map.remove(key);
                        left++;

                }

                max = Math.max(max, (right-left+1));

        }

        return max;
        
    }
}