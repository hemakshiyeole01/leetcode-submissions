class Solution {
    public int subarraySum(int[] nums, int k) {
        int count=0;
        int ps =0;
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        for(int n:nums){
            ps+=n;
            if(map.containsKey(ps-k)){
                count+=map.get(ps-k);
            }
            map.put(ps,map.getOrDefault(ps,0)+1);
        }
        return count;
    }
}

// sliding window doesnt work as nums conatins negative values a well....so many subarrays can also be possible
// ps[r]-ps[l]=k so we find count ps[r]-k their and store it in map to get how many array give same compliment