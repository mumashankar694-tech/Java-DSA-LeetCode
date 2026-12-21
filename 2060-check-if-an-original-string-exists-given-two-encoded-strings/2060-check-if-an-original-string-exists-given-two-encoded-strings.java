class Solution {
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        // 0 = unvisited, 1 = true, -1 = false
        Byte[][][] memo = new Byte[n1 + 1][n2 + 1][OFFSET * 2 + 1];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Byte[][][] memo) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (i == n1 && j == n2) {
            return diff == 0;
        }

        int dIdx = diff + OFFSET;
        if (dIdx < 0 || dIdx >= memo[0][0].length) {
            return false;
        }
        if (memo[i][j][dIdx] != null) {
            return memo[i][j][dIdx] == 1;
        }

        boolean ans = false;

        // Case 1: s1[i] is a digit -> try all splits of consecutive digits
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            int k = i;
            while (k < n1 && Character.isDigit(s1.charAt(k)) && k - i < 3) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                    ans = true;
                    break;
                }
                k++;
            }
        }
        // Case 2: s2[j] is a digit -> try all splits of consecutive digits
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            int k = j;
            while (k < n2 && Character.isDigit(s2.charAt(k)) && k - j < 3) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                    ans = true;
                    break;
                }
                k++;
            }
        }
        // Case 3: Both are at letters (or one is at end)
        else {
            if (diff == 0) {
                if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                    ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
                }
            } else if (diff > 0) {
                // s1 has extra wildcard length ahead of s2
                if (j < n2) {
                    ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
                }
            } else {
                // s2 has extra wildcard length ahead of s1
                if (i < n1) {
                    ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
                }
            }
        }

        memo[i][j][dIdx] = (byte) (ans ? 1 : -1);
        return ans;
    }
}