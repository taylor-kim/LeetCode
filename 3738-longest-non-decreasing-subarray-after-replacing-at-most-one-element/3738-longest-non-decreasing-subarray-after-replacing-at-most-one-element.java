class Solution {
    public int longestSubarray(int[] nums) {
        return hint(nums);
    }

    public int hint(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        prefix[0] = 1;
        suffix[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                prefix[i] = prefix[i - 1] + 1;
            } else {
                prefix[i] = 1;
            }

            int j = n - i - 1;

            if (nums[j] <= nums[j + 1]) {
                suffix[j] = suffix[j + 1] + 1;
            } else {
                suffix[j] = 1;
            }
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.max(prefix[i], suffix[i]));
        }

        ans = Math.min(ans + 1, n);

        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, prefix[i - 1] + suffix[i + 1] + 1);
            }
        }

        return ans;
    }

    public int mySol4_fail(int[] nums) {
        int a = sw(nums, 1);
        int[] reversed = IntStream.range(0, nums.length).map(i -> nums[nums.length - 1 - i]).toArray();
        int b = sw(reversed, -1);

        return Math.max(a, b);
    }

    public int sw(int[] nums, int sign) {
        int ans = 0;

        int left = 0;
        int right = 1;
        int change = -1;
        int origin = 0;

        while (right < nums.length) {
            if (sign * nums[right - 1] <= sign * nums[right]) {
                right++;
                continue;
            }

            if (change < 0) {
                change = right;
                origin = nums[change];

                nums[change] = nums[change - 1];
            } else {
                ans = Math.max(ans, right - left);

                left = change;
                nums[change] = origin;
                change = -1;
            }

            right++;
        }

        ans = Math.max(ans, right - left);

        return ans;
    }

    public int mySol3_fail(int[] nums) {
        int left = 0;

        List<int[]> groups = new ArrayList();

        for (int right = 1; right < nums.length; right++) {
            if (nums[right - 1] <= nums[right]) continue;

            groups.add(new int[] {left, right - 1});

            left = right;
        }

        groups.add(new int[] {left, nums.length - 1});

        for (int[] each : groups) {
            System.out.println(Arrays.toString(each));
        }

        int ans = 0;

        int[] prev = {0, -1};

        for (int i = 0; i < groups.size(); i++) {
            int[] pos = groups.get(i);
            // System.out.println("pos:%s".formatted(Arrays.toString(pos)));
            int length = pos[1] - pos[0] + 1;
            ans = Math.max(ans, Math.min(length + 1, nums.length));

            // System.out.println("length:%d".formatted(length));

            if (prev[1] + 2 == pos[0] && nums[prev[1]] <= nums[pos[0]]) {
                int prevLength = prev[1] - prev[0] + 1;
                ans = Math.max(ans, prevLength + length + 1);

                // System.out.println("prevLength:%d + length:%d".formatted(prevLength, length));
            }

            prev = pos;
        }

        return ans;
    }

    public int mySol2_fail_misunderstood(int[] nums) {
        int ans = 1;

        List<Integer> list = new ArrayList();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int index = rightmost(list, num);

            if (index < 0) {
                index = -(index + 1);
            }

            if (index >= list.size()) {
                list.add(num);
            } else {
                list.set(index, num);
            }

            // System.out.println("i:%d, index:%d, list:%s".formatted(i, index, list));
        }

        return Math.min(list.size() + 1, nums.length);
    }

    private int rightmost(List<Integer> list, int num) {
        int lo = 0;
        int hi = list.size();

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;

            if (list.get(mid) <= num) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        return lo;
    }

    public int mySol_fail(int[] nums) {
        return topdown(nums, 0, 1, new Integer[nums.length][2]);
    }

    public int topdown(int[] nums, int index, int change, Integer[][] memo) {
        if (index >= nums.length) {
            System.out.println(Arrays.toString(nums));
            return 0;
        }

        if (memo[index][change] != null) return memo[index][change];

        int include = 1;

        for (int next = index + 1; next < nums.length; next++) {
            if (nums[index] <= nums[next]) {
                int ret = topdown(nums, next, change, memo) + 1;

                include = Math.max(include, ret);
            } else if (change > 0) {
                if (index == 0 || nums[index - 1] <= nums[next]) {
                    int origin = nums[index];

                    if (index > 0) {
                        nums[index] = nums[index - 1];
                    } else {
                        nums[index] = nums[next];
                    }
                    
                    int ret = topdown(nums, next, change - 1, memo) + 1;
                    nums[index] = origin;

                    include = Math.max(include, ret);
                } else {
                    int origin = nums[next];
                    nums[next] = nums[index];

                    int ret = topdown(nums, next, change - 1, memo) + 1;

                    nums[next] = origin;

                    include = Math.max(include, ret);
                }
            }
        }

        int exclude = topdown(nums, index + 1, change, memo);

        return memo[index][change] = Math.max(include, exclude);
    }
}