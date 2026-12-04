class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        Deque<Integer> stack = new ArrayDeque<>();

        int [] result = new int[temperatures.length];

        //Arrays.fill(result,0);

        for(int i=0; i<temperatures.length; i++){

            while(!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]){
                int previousIndex = stack.pop();
                int difference = i - previousIndex;

                result[previousIndex] = difference;

                
            }

             stack.push(i);
        }

        return result;

       
        
    }
}
