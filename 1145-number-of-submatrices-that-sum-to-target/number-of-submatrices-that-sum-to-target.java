import java.util.HashMap;
import java.util.Map;

class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int totalCount = 0;

        // 1. Fix the top row
        for (int r1 = 0; r1 < rows; r1++) {
            int[] colSum = new int[cols];

            // 2. Expand the bottom row downward
            for (int r2 = r1; r2 < rows; r2++) {
                for (int c = 0; c < cols; c++) {
                    colSum[c] += matrix[r2][c];
                }

                // 3. Count 1D subarrays in colSum that sum to target (LeetCode 560)
                totalCount += countSubarraysWithSum(colSum, target);
            }
        }

        return totalCount;
    }

    private int countSubarraysWithSum(int[] nums, int target) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {
            prefixSum += num;
            count += prefixCount.getOrDefault(prefixSum - target, 0);
            prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }
}
