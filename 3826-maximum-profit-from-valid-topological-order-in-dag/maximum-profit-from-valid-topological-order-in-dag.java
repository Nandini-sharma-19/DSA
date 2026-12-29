class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        long[] dp = new long[totalMasks];
        Arrays.fill(dp, -1L);
        dp[0] = 0L;

        for (int mask = 0; mask < totalMasks; mask++) {
            long current = dp[mask];
            if (current == -1L) {
                continue;
            }

            long pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                int bit = 1 << v;
                if ((mask & bit) == 0 && (mask & prereq[v]) == prereq[v]) {
                    int nextMask = mask | bit;
                    long candidate = current + score[v] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return (int) dp[totalMasks - 1];
    }
}