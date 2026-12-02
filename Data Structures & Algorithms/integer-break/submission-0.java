class Solution {
    public int integerBreak(int n) {

        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);

        return fun(n, dp);
    }

    private int fun(int n, int[] dp) {

        // Base case
        if(n == 1) return 0;
        if(n == 2) return 1; //maine likhi, clarity ke liye, bcz for me, base case means jiss question ka ans apko pehle se pata ho.

        int maxProduct = 0;

        if(dp[n] != -1) return dp[n];

        // Try all possible splits
        for(int i = 1; i < n; i++) {

            // Remaining number ko mat todo
            int noBreak = i * (n-i);

            // Remaining number ko further todo
            int furtherBreak = i * fun(n-i, dp);

            int best = Math.max(noBreak, furtherBreak);

            maxProduct = Math.max(maxProduct, best);
        }

        return dp[n] = maxProduct;
    }
}