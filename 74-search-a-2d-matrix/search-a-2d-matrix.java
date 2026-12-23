class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r=findR(matrix,target);
        if (r == -1) {
            return false;
        }
        return findT(matrix,target,r);
    }
    private int findR(int[][] matrix, int target){
        int low=0;
        int high=matrix.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(matrix[mid][0]<=target && matrix[mid][matrix[mid].length-1]>=target){
                return mid;
            }else if(matrix[mid][0]>target){
                high=mid-1;
            }else{
                low= mid+1;
            }
        }
        return -1;
    }
    private boolean findT(int[][] matrix, int target,int r){
        int low=0;
        int high=matrix[0].length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(matrix[r][mid]==target){
                return true;
            }else if(matrix[r][mid]>target){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return false;
    }
}