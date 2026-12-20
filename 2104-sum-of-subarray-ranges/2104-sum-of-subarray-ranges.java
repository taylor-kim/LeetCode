class Solution {
    public long subArrayRanges(int[] nums) {
        return editorial_stack(nums);
    }

    public long editorial_stack(int[] nums) {
        int n = nums.length;

        Stack<Integer> stack = new Stack();
        stack.push(-1);

        long minSum = getValue(nums, stack, -1);

        stack.clear();
        stack.push(-1);
        long maxSum = getValue(nums, stack, 1);

        return maxSum + minSum;
    }

    private long getValue(int[] nums, Stack<Integer> stack, int sign) {
        int n = nums.length;
        long ans = 0;

        for (int i = 0; i <= n; i++) {
            while (stack.size() > 1 && (i == n || sign * nums[stack.peek()] <= sign * nums[i])) {
                int mid = stack.pop();
                long subCount = (long)nums[mid] * (i - mid) * (mid - stack.peek());

                ans += sign * subCount;
            }

            stack.push(i);
        }

        return ans;
    }

    public long mySol(int[] nums) {
        int n = nums.length;
        long ans = 0;

        for (int i = 0; i < n; i++) {
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            for (int j = i; j < n; j++) {
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);

                ans += max - min;
            }
        }

        return ans;
    }
}