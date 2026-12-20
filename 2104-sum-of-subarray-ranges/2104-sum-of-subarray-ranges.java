class Solution {
    public long subArrayRanges(int[] nums) {
        return mySol(nums);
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