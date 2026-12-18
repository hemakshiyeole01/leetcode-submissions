class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> set = new TreeSet<>();
        for (int i = 0; i < nums.length; i++) {
            // 1. Automatically keep only elements within indexDiff
            if (i > indexDiff) {
                set.remove((long) nums[i - indexDiff - 1]);
            }

            // 2. Check if ANY element in the window is within valueDiff
            long num = (long) nums[i];
            Long floor = set.floor(num + valueDiff);
            if (floor != null && floor >= num - valueDiff) {
                return true;
            }

            // 3. Add current element after checking (guarantees i != j)
            set.add(num);
        }
        return false;
    }
}
