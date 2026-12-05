import java.util.Arrays;

class Solution {
    public int[] getAverages(int[] nums, int k) {
        int n = nums.length;
        int window = k + k + 1;
        
        int[] avg = new int[n];
        Arrays.fill(avg, -1); // Fills the whole array with -1 automatically
        
        // Fix 1: Check if the full window fits inside the array
        if (window > n) {
            return avg;
        }
        
        // Fix 2: Use 'long' so large sums don't overflow
        long sum = 0;
        for (int i = 0; i < window; i++) {
            sum += nums[i];
        }
        
        // Fix 3: Divide before casting to int
        avg[k] = (int) (sum / window);
        
        for (int i = window; i < n; i++) {
            sum -= nums[i - window];
            sum += nums[i];
            avg[i - k] = (int) (sum / window);
        }
        
        return avg;
    }
}
