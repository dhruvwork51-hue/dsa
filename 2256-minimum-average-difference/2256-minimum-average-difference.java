class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;

        for (int num : nums) {
            total += num;
        }

        long prefix = 0;
        long minDiff = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < n; i++) {
            prefix += nums[i];

            long left = prefix / (i + 1);
            long right = (i == n - 1) ? 0 : (total - prefix) / (n - i - 1);

            long diff = Math.abs(left - right);

            if (diff < minDiff) {
                minDiff = diff;
                result = i;
            }
        }

        return result;
    }
}