class Solution {
    public int evalRPN(String[] tokens) {
        Set<String> operators = Set.of("+", "-", "*", "/");
        Deque<Integer> stack = new ArrayDeque<>();

        for (String token : tokens) {
            if (operators.contains(token)) {
                int b = stack.pop(); // Second operand (popped first)
                int a = stack.pop(); // First operand
                
                switch (token) {
                    case "+" -> stack.push(a + b);
                    case "-" -> stack.push(a - b);
                    case "*" -> stack.push(a * b);
                    case "/" -> stack.push(a / b);
                }
            } else {
                // Handles single digits, multi-digit numbers, and negative numbers
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }
}
