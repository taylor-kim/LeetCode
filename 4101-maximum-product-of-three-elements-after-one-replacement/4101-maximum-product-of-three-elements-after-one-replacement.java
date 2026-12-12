class Solution {
    public long maxProduct(int[] nums) {
        return mySol(nums);
    }

    public long mySol(int[] nums) {
        long c = (long)1e5;

        int a = 0;
        int b = 0;

        for (int num : nums) {
            num = Math.abs(num);

            if (a < num) {
                b = a;
                a = num;
            } else if (b < num) {
                b = num;
            }
        }

        return c * a * b;
    }
}