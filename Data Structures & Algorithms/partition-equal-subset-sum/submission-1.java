class Solution {

    public boolean canPartition(int[] nums) { //memoization

        int total = 0;

        for (int num : nums) {
            total += num;
        }

        // Odd total cannot be divided equally
        if (total % 2 != 0) {
            return false;
        }

        int target = total / 2; //bcz q said partition the array into 2 subsets
       
        int n = nums.length;
        Boolean[][] dp = new Boolean[n][target+1];
        
        return solve(nums, 0, target, dp);
    }

    private boolean solve(int[] nums, int i, int target, Boolean[][] dp) {

        // Target achieved
        if (target == 0) {
            return true;
        }

        // Target not achieved + numbers bhi khatm hoge
        if (i == nums.length) {
            return false;
        }

        if(dp[i][target] != null) 
          return dp[i][target];

        boolean include = false;
        boolean exclude = solve(nums, i + 1, target, dp);

        if (nums[i] <= target) {
            include = solve(nums, i + 1, target - nums[i], dp);
        }

        boolean ans = include || exclude;

        return dp[i][target] = ans;
    }
}

//base case. intezam to stop recursive calls. so kuch aisa likhdo, jiska jawab hamein already pata h, jiske aage calls jaa hi nhi payenge.
//5 dec 2026, dp revision