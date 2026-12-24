class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int left = 0;
        int right = m-1;
        int mid = 0;
        while(left<=right){
            mid = left+(right-left)/2;
            if(target<matrix[mid][0]){
                right = mid-1;
            }
            else{
                left = mid+1;
            }
        }
        if(right<0){
            return false;
        }
        int targetCol = right;
        left = 0;
        right = n-1;
        while(left<=right){
            int midTarget = left+(right-left)/2;
            if(target==matrix[targetCol][midTarget]){
                return true;
            }
            else if(target<matrix[targetCol][midTarget]){
                right = midTarget-1;
            }
            else{
                left = midTarget+1;
            }
        }
        return false;
    }
}
