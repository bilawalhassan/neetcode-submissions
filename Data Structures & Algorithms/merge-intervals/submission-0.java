class Solution {
    public int[][] merge(int[][] intervals) {
        
        int n = intervals.length;

        Deque<int[]> stack = new ArrayDeque<>();

        List<int[]> result= new ArrayList<>();

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        for(int [] interval: intervals){
            
            if(stack.isEmpty()){
                stack.push(interval);
            }
            else{
                if(stack.peek()[1] >= interval[0]){

                        int [] temp = stack.pop();
                        stack.push(new int[]{temp[0],Math.max(temp[1],interval[1])});
                }
                else{
                    result.add(stack.pop());
                    stack.push(interval);
                }
            } 
        }

        if (!stack.isEmpty()) {
            result.add(stack.pop());
        }

        return result.toArray(new int[result.size()][]);

    }
}
