class Solution {
    public long countSubarrays(int[] nums, long k) {
        int n=nums.length;
        if(k<1||n<0){
            return 0;
        }
        long count=0;
        long sum=0;
        long score=1;
        int l=0;
        for(int r=0;r<n;r++){
            int window=r-l+1;
            sum+=nums[r];
            score=(long)(sum*window);
            while(l <= r && score>=k){
                sum-=nums[l];
                l++;
                window=r-l+1;
                score=(long)(sum*window);
            }
            count+=window;
        }
        return count;
    }
}