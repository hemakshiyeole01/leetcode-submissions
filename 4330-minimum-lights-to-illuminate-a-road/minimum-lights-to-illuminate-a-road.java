class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark start and end+1 of each existing bulb's coverage
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n, i + v + 1)]--;
            }
        }

        // Sentinel at index n forces any trailing dark segment at the end to flush
        diff[n]++;

        // 2. Sweep with running prefix sum and count new bulbs per dark segment
        int isLit = 0;
        int darkLen = 0;
        int ans = 0;

        for (int i = 0; i <= n; i++) {
            isLit += diff[i];
            if (isLit > 0) {
                ans += (darkLen + 2) / 3; // Ceiling of darkLen / 3
                darkLen = 0;
            } else {
                darkLen++;
            }
        }

        return ans;
    }
}
