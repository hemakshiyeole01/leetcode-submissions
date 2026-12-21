class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] diff=new int[n+1];
        for(int[] arr:bookings){
            diff[arr[0]-1]+=arr[2];
            diff[arr[1]]-=arr[2];
        }
        for(int i=1;i<n;i++){
            diff[i]+=diff[i-1];
        }
        return Arrays.copyOf(diff,n);
    }
}