class Solution {

    public int countStudents(int[] students, int[] sandwiches) {

        int rotation =0;
        Deque<Integer> queue = new ArrayDeque<>(); 
        Deque<Integer> stack = new ArrayDeque<>(); 
        
        for(int i=0; i<students.length; i++)
            queue.offer(students[i]);
        
        for(int i= sandwiches.length -1; i>= 0; i--){
                stack.push(sandwiches[i]);
        }

        while(!queue.isEmpty() && !stack.isEmpty() && rotation < queue.size()){
            if(queue.peek() == stack.peek()){
                queue.pop();
                stack.pop();
                rotation =0;
            }
            else{
                int student =  queue.pop();
                queue.offerLast(student);
                rotation++;
                
            }
        }

        return queue.size();
    }
}