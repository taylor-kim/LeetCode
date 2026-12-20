class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        return editorial3(s, t);
    }

    public boolean editorial3(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] suffix = new int[n + 1];

        Arrays.fill(suffix, -1);
        suffix[n] = m;

        for (int i = n - 1, j = m - 1; i >= 0 && j >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            suffix[i] = j--;
        }

        int prefix = -1;

        for (int i = 0; i < n; i++) {
            if (suffix[i + 1] - prefix >= 2) return true;

            prefix++;

            while (prefix < m && t.charAt(prefix) != s.charAt(i)) {
                prefix++;
            }

            if (prefix >= m) return false;
        }

        return false;
    }

    public boolean editorial2(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int a = 0;
        int b = 0;

        for (int i = 0; i < m; i++) {
            int ch = t.charAt(i);

            b = Math.max(a + 1, b < n && s.charAt(b) == ch ? b + 1 : b);

            if (a < n && s.charAt(a) == ch) {
                a++;
            }
        }

        return b >= n;
    }
    
    public boolean editorial(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int match = -1;
        int change = -1;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i);

            while (change + 1 < m && t.charAt(change + 1) != ch) {
                change++;
            }
            change++;

            change = Math.min(change, match + 1);

            while (match + 1 < m && t.charAt(match + 1) != ch) {
                match++;
            }
            match++;

            if (change >= m) return false;
        }

        return true;
    }

    public boolean mySol_mle(String s, String t) {
        return topdown(s, t, 0, 0, 1, new Boolean[s.length()][t.length()][2]);
    }

    public boolean topdown(String s, String t, int i, int j, int change, Boolean[][][] memo) {
        if (i >= s.length()) return true;

        if (j >= t.length()) return false;

        if (memo[i][j][change] != null) return memo[i][j][change];

        if (s.charAt(i) == t.charAt(j)) {
            return memo[i][j][change] = topdown(s, t, i + 1, j + 1, change, memo);
        } else if (change > 0) {
            return memo[i][j][change] = topdown(s, t, i + 1, j + 1, change - 1, memo) || topdown(s, t, i, j + 1, change, memo);
        } else {
            return memo[i][j][change] = topdown(s, t, i, j + 1, change, memo);
        }
    }
}