class Solution {
    public int climbStairs(int n) { 

        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);

        return fun(n, dp) ;
    }

    int fun(int n, int[] dp) {

     if(n == 1) return 1; //1 way.. cz n>=1 always
     if(n == 2) return 2; //2 distinct ways: direct 2nd stair ya 1st stair then 2nd stair

     if(dp[n]!=-1) return dp[n];

     return dp[n] = fun(n-1, dp) + fun(n-2, dp);
    }
}

//base case, jinn questions ka jawab hamein for sure pata hai