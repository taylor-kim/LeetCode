class Solution {
    public int minimumAverageDifference(int[] nums) {
        return mySol(nums);
    }

    public int mySol(int[] nums) {
        long lSum = 0;
        long rSum = 0;

        for (int num : nums) rSum += num;

        long minDiff = Long.MAX_VALUE;
        int ans = -1;

        for (int i = 0; i < nums.length; i++) {
            lSum += nums[i];
            rSum -= nums[i];

            long lav = lSum / (i + 1);
            // long rav = nums.length - i - 1 != 0 ? rSum / (nums.length - i - 1) : 0;
            long rav = rSum / Math.max(nums.length - i - 1, 1);
            long diff = Math.abs(lav - rav);

            if (minDiff > diff) {
                ans = i;
                minDiff = diff;
            }
        }

        return ans;
    }
}