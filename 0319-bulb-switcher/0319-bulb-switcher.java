class Solution {
    public int bulbSwitch(int n) {
        return editorial(n);
    }

    public int editorial(int n) {
        int ans = 0;

        for (int i = 1; i <= n; i++) {
            double sqrt = Math.sqrt(i);
            int d = (int)sqrt;
            double fraction = sqrt - d;

            if (fraction == 0) ans++;
        }

        return ans;
    }
}