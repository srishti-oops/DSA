
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;
        Stack<Integer> maxStack = new Stack<>();
        Stack<Integer> minStack = new Stack<>();
        for (int i = 0; i <= n; i++) {
            while (!maxStack.isEmpty() && (i == n || nums[maxStack.peek()] < nums[i])) {
                int j = maxStack.pop();
                int left = maxStack.isEmpty() ? -1 : maxStack.peek();
                ans += (long) nums[j] * (j - left) * (i - j);
            }
            maxStack.push(i);
            while (!minStack.isEmpty() && (i == n || nums[minStack.peek()] > nums[i])) {
                int j = minStack.pop();
                int left = minStack.isEmpty() ? -1 : minStack.peek();
                ans -= (long) nums[j] * (j - left) * (i - j);
            }
            minStack.push(i);
        }
        return ans;
    }
}
