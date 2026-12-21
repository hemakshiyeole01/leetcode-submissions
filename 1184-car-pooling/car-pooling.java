class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] diff=new int[1001];
        for(int[] arr: trips){
            diff[arr[1]]+=arr[0];
            diff[arr[2]]-=arr[0];
        }
        int total=0;
        for(int d:diff){
            total+=d;
            if(total>capacity){
                return false;
            }
        }
        return true;
    }
}