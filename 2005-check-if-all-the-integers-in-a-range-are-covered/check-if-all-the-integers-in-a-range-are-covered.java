class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int[] diff = new int[52];
        for (int[] arr : ranges) {
            diff[arr[0]] += 1;
            diff[arr[1] + 1] -= 1;
        }
        for (int i = 1; i <= right; i++) {
            diff[i] += diff[i - 1];
            if (i >= left && diff[i] < 1) {
                return false;
            }
        }
        return true;
    }
}