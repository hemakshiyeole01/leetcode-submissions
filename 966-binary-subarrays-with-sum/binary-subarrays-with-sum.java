class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int[] freq=new int[nums.length+1];
        int count=0;
        freq[0]++;
        int ps=0;
        for(int i=0;i<nums.length;i++){
            ps+=nums[i];
            if(ps>=goal){
                count+=freq[ps-goal];
            }
            freq[ps]++;
        }
        return count;
    }
}