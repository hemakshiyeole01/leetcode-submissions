import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // pre[v] stores a bitmask of all nodes u that must appear before v
        int[] pre = new int[n];
        for (int[] edge : edges) {
            pre[edge[1]] |= (1 << edge[0]);
        }

        int maxMask = 1 << n;
        int[] dp = new int[maxMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        // Iterate over all possible subsets of processed nodes
        for (int mask = 0; mask < maxMask; mask++) {
            if (dp[mask] == -1) {
                continue; // Unreachable state
            }

            // 1-based position for the next node to be added
            int pos = Integer.bitCount(mask) + 1;

            // Try adding every unvisited node v whose prerequisites are satisfied
            for (int v = 0; v < n; v++) {
                // Check if v is already in mask or if any prerequisite of v is missing
                if ((mask & (1 << v)) == 0 && (mask & pre[v]) == pre[v]) {
                    int nextMask = mask | (1 << v);
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + pos * score[v]);
                }
            }
        }

        return dp[maxMask - 1];
    }
}
