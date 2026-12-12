import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        long a = (long) nums[0] * nums[1];
        long b = (long) nums[n - 1] * nums[n - 2];
        long c = (long) nums[0] * nums[n - 1];

        long maxPair = Math.max(Math.max(Math.abs(a), Math.abs(b)), Math.abs(c));

        long ans = maxPair * 100000;

        if (n >= 4) {
            long x = (long) nums[0] * nums[1] * nums[n - 1];
            long y = (long) nums[n - 3] * nums[n - 2] * nums[n - 1];

            ans = Math.max(ans, Math.max(x, y));
        }

        return ans;
    }
}