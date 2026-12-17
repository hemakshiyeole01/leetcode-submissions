class Solution {
    public int longestConsecutive(int[] nums) {

        HashMap<Integer,Integer> map=new HashMap<>();
        int maxLen=0;

        for(int n:nums){

            if (map.containsKey(n)) continue;

            int left=map.getOrDefault(n-1,0);
            int right =map.getOrDefault(n+1,0);
            int len=left+right+1;

            maxLen=Math.max(maxLen,len);
            map.put(n,len);

            map.put(n - left, len);
            map.put(n + right, len);

        }
        
        return maxLen;
    }
}