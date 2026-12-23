class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        //only 1 element
        if (n == 1) return 0;
        //allows border index to be at peak (n==2 => both at border)+general border
        if (nums[0] > nums[1]) return 0; 
        if (nums[n - 1] > nums[n - 2]) return n - 1;
        //when peak not at border
        int low = 1;
        int high = n - 2;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > nums[mid - 1] && nums[mid] > nums[mid + 1]) {
                return mid;
            } else if (nums[mid] < nums[mid + 1]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
