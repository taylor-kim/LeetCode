class Solution {
    public int bulbSwitch(int n) {
        return editorial(n);
    }

    public int editorial(int n) {
        // we need to find perfect sqaures lte n.
        // x^2 <= n
        // x <= Math.sqrt(n);

        return (int)Math.sqrt(n);
    }

    public int mySol_after_read_part_of_editorial(int n) {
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