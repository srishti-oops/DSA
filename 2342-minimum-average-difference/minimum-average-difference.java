
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0, prefix = 0, minDiff = Long.MAX_VALUE;
        int ans = 0, n = nums.length;
        for (int num : nums) total += num;
        for (int i = 0; i < n; i++) {
            prefix += nums[i];
            total -= nums[i];
            long left = prefix / (i + 1);
            long right = (i == n - 1) ? 0 : total / (n - i - 1);
            long diff = Math.abs(left - right);
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}
