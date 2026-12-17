import java.util.HashMap;
import java.util.Map;

class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // 1. Convert each row into an in-place prefix sum array
        for (int row = 0; row < rows; row++) {
            for (int col = 1; col < cols; col++) {
                matrix[row][col] += matrix[row][col - 1];
            }
        }

        int result = 0;

        // 2. Fix left column (startCol) and right column (j)
        for (int startCol = 0; startCol < cols; startCol++) {
            for (int j = startCol; j < cols; j++) {
                Map<Integer, Integer> mp = new HashMap<>();
                mp.put(0, 1);
                int cumSum = 0;

                // 3. Scan downwards across rows (LeetCode 560)
                for (int row = 0; row < rows; row++) {
                    cumSum += matrix[row][j] - (startCol > 0 ? matrix[row][startCol - 1] : 0);

                    if (mp.containsKey(cumSum - target)) {
                        result += mp.get(cumSum - target);
                    }

                    mp.put(cumSum, mp.getOrDefault(cumSum, 0) + 1);
                }
            }
        }

        return result;
    }
}
