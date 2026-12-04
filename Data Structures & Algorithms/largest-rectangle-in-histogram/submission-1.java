class Solution {
    public int largestRectangleArea(int[] heights) {

        int maxArea = 0;
        int size = heights.length;
        int[] stack = new int[size + 1];
        int top = -1;

        for (int i = 0; i <= size; i++) {
            int currentHeight = (i == size) ? 0 : heights[i];

            while (top != -1 && heights[stack[top]] >= currentHeight) {
                int height = heights[stack[top--]];
                int leftMost = (top == -1) ? 0 : stack[top] + 1;
                int rightMost = i - 1;
                maxArea = Math.max(maxArea, height * (rightMost - leftMost + 1));
            }
            stack[++top] = i;
        }

        return maxArea;

    }

}
