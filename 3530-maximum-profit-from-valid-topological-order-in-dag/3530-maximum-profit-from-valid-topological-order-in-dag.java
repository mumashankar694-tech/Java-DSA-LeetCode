import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereqMask[v] |= (1 << u);
        }

        int fullMask = 1 << n;
        int[] dp = new int[fullMask];
        Arrays.fill(dp, Integer.MIN_VALUE / 2);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            int current = dp[mask];
            if (current < 0) {
                continue;
            }
            int nextPos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) {
                    continue;
                }
                if ((prereqMask[v] & mask) != prereqMask[v]) {
                    continue;
                }
                int nextMask = mask | (1 << v);
                int candidate = current + score[v] * nextPos;
                if (candidate > dp[nextMask]) {
                    dp[nextMask] = candidate;
                }
            }
        }

        return dp[fullMask - 1];
    }
}