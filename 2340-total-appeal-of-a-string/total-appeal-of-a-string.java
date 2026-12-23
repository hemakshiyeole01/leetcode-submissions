class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);
        
        long curSum = 0;
        long totalAppeal = 0;
        
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            curSum += i - lastPos[idx];
            totalAppeal += curSum;
            lastPos[idx] = i;
        }
        
        return totalAppeal;
    }
}
