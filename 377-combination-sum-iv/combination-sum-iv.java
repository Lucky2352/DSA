
class Solution {
    int recursion(int i, int[] nums, int[][] dp, int target) {
        if(target == 0) return 1;
        if(i >= nums.length) return 0;
        if(dp[i][target] != -1) return dp[i][target];
        int left = 0;
        if(target - nums[i] >= 0) {
            left = recursion(0, nums, dp, target - nums[i]);
        }
        int right = recursion(i + 1, nums, dp, target);
        return dp[i][target] = left + right;
    }
    public int combinationSum4(int[] nums, int target) {
        int[][] dp = new int[nums.length][target + 1];
        for(int i = 0; i < nums.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        return recursion(0, nums, dp, target);
    }
}