class Solution {
    public int sumSubarrayMins(int[] arr) {
        return mySol(arr);
    }

    public int mySol(int[] nums) {
        int n = nums.length;
        int mod = (int)1e9 + 7;
        long ans = 0;

        Stack<Integer> stack = new Stack();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] >= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();

                ans = (ans + (long)nums[mid] * (i - mid) * (mid - left)) % mod;
            }

            stack.push(i);
        }

        return (int)ans;
    }
}