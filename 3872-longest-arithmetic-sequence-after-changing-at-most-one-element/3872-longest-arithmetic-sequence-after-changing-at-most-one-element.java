class Solution {
    public int longestArithmetic(int[] nums) {
        return editorial(nums);
    }

    public int editorial(int[] nums) {
        int n = nums.length;

        if (n <= 2) return n;

        int[][] prefix = new int[n][2];
        int[][] suffix = new int[n][2];
        prefix[0][0] = 1;
        prefix[0][1] = 2;
        suffix[n - 1][0] = 1;
        suffix[n - 1][1] = 3;

        int ans = 2;

        for (int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i - 1];

            if (i > 1 && diff == prefix[i - 1][1]) {
                prefix[i][0] = prefix[i - 1][0] + 1;
            } else {
                prefix[i][0] = 2;
            }

            prefix[i][1] = diff;

            int j = n - i - 1;

            diff = nums[j + 1] - nums[j];

            if (j < n - 2 && diff == suffix[j + 1][1]) {
                suffix[j][0] = suffix[j + 1][0] + 1;
            } else {
                suffix[j][0] = 2;
            }

            suffix[j][1] = diff;

            ans = Math.max(ans, Math.max(prefix[i][0], suffix[j][0]));
        }

        if (ans == n) return ans;

        ans++;

        for (int i = 1; i < n - 1; i++) {
            int d = nums[i + 1] - nums[i - 1];

            if (d % 2 != 0) continue;

            int diff = d / 2;

            if (prefix[i - 1][1] == diff) {
                ans = Math.max(ans, prefix[i - 1][0] + 2);
            }

            if (suffix[i + 1][1] == diff) {
                ans = Math.max(ans, suffix[i + 1][0] + 2);
            }

            if (prefix[i - 1][1] == diff && suffix[i + 1][1] == diff) {
                ans = Math.max(ans, prefix[i - 1][0] + 1 + suffix[i + 1][0]);
            }
        }

        return ans;
    }

    public int mySol_after_hint_fail(int[] nums) {
        int n = nums.length;

        if (n <= 2) return n;

        int[] prefix = new int[n];
        int[] suffix = new int[n];
        prefix[0] = 1;
        prefix[1] = 2;
        suffix[n - 1] = 1;
        suffix[n - 2] = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i - 1] - nums[i - 2] == nums[i] - nums[i - 1]) {
                prefix[i] = prefix[i - 1] + 1;
            } else {
                prefix[i] = 2;
            }

            int j = n - i - 1;

            if (nums[j + 2] - nums[j + 1] == nums[j + 1] - nums[j]) {
                suffix[j] = suffix[j + 1] + 1;
            } else {
                suffix[j] = 2;
            }
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.max(prefix[i], suffix[i]) + 1);
        }

        for (int i = 1; i < n - 1; i++) {
            Integer diffL = i == 1 ? null : nums[i - 1] - nums[i - 2];
            Integer diffR = i == n - 2 ? null : nums[i + 2] - nums[i + 1];

            if (diffL == null || diffR == null || diffL == diffR && (nums[i + 1] - nums[i - 1] == diffL)) {
                ans = Math.max(ans, prefix[i - 1] + suffix[i + 1] + 1);
            }
        }

        return Math.min(ans, n - 1);
    }

    public int mySol_fail(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> diffs = new HashMap();
        Map<Integer, Integer> changed = new HashMap();

        int ans = Math.min(2, n);

        for (int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i - 1];

            Set<Integer> removed = new HashSet();

            // System.out.println(diffs);
            // System.out.println(changed);
            // System.out.println("");

            for (int prev : diffs.keySet()) {
                if (!changed.containsKey(prev) && prev == diff) {
                    diffs.put(prev, diffs.get(prev) + 1);

                    ans = Math.max(ans, Math.min(diffs.get(prev) + 1, n));
                } else if (!changed.containsKey(prev)) {
                    changed.put(prev, i);

                    diffs.put(prev, diffs.get(prev) + 1);

                    ans = Math.max(ans, diffs.get(prev));
                } else {
                    int changedIndex = changed.get(prev);

                    if (changedIndex + 1 == i && nums[changedIndex - 1] == nums[i] - 2 * prev) {
                        diffs.put(prev, diffs.get(prev) + 1);

                        ans = Math.max(ans, diffs.get(prev));
                    } else {
                        removed.add(prev);
                    }
                }
            }

            if (!diffs.containsKey(diff)) {
                diffs.put(diff, 2);
            }

            for (int r : removed) {
                diffs.remove(r);
                changed.remove(r);
            }
        }

        return ans;
    }
}