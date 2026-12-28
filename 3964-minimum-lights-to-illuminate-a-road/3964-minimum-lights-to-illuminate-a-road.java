class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark intervals illuminated by existing working bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Prefix sum + greedy placement for dark gaps
        int coverage = 0;
        int added = 0;
        int i = 0;

        while (i < n) {
            coverage += diff[i];
            if (coverage > 0) {
                i++;
            } else {
                // Place bulb as far right as possible while still covering i
                added++;
                int bulbPos = Math.min(n - 1, i + 1);
                int coverEnd = Math.min(n - 1, bulbPos + 1);

                // Skip all indices [i .. coverEnd], accumulating any diff deltas inside them
                int next = i + 1;
                while (next <= coverEnd) {
                    coverage += diff[next];
                    next++;
                }
                i = next;
            }
        }

        return added;
    }
}