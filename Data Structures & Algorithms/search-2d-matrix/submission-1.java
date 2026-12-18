class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        //rows * colums = 12
        //
        //mid = 6 
        //if(mid > rows)
        //row = mid / column.length = 1 

        //mid = 16   8  X 4 = 
        
        int left = 0;
        int right = (matrix[0].length * matrix.length) -1;
        

        while(left <= right){

            int mid = left + (right -left)/2;

            int row = mid / matrix[0].length; 

            int temp = mid;

            int col = mid % matrix[0].length; 

            if(target == matrix[row][col])
                return true;

            if(target > matrix[row][col])
            {
                left = mid + 1;
            }
            else{
                right = mid -1;
            }
        }
        
        return false;
    }
}
