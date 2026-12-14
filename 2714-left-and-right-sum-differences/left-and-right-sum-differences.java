class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] ans= new int[nums.length];
        int lSum=0;
        int rSum=0;
        for(int x:nums){
            rSum+=x;
        }
        for(int i=0;i<nums.length;i++){
            rSum-=nums[i];
            ans[i]=Math.abs(rSum-lSum);
            lSum+=nums[i];
        }
        return ans;
    }
}