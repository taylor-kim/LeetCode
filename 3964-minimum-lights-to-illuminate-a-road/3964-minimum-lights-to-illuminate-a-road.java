class Solution {
    public int minLights(int[] lights) {
        return mySol(lights);
    }

    public int mySol(int[] lights) {
        int n = lights.length;
        int[] diffs = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                diffs[Math.max(0, i - lights[i])]++;
                diffs[Math.min(n - 1, i + lights[i]) + 1]--;
            }
        }

        for (int i = 1; i < n; i++) {
            if (diffs[i - 1] == 0) continue;

            diffs[i] += diffs[i - 1];
        }

        // System.out.println(Arrays.toString(diffs));

        int ans = 0;
        int installed = -1;

        for (int i = 0; i < n; i++) {
            if (diffs[i] == 0) {
                if (installed < 0 || i - installed > 2) {
                    installed = i;
                    ans++;
                }
            }
        }

        return ans;
    }
}