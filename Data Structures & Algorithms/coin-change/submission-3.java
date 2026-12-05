
class Solution {  //memoization

    static final int INF = 1000000 ; //inf must be > max valid answer

    public int coinChange(int[] coins, int amount) {

        int[][] dp = new int[coins.length][amount+1];
         
        for(int[] rw: dp) 
           Arrays.fill(rw, -1);

        int ans = fun(coins, 0, amount, dp);

        return ans == INF ? -1 : ans;
    }

    static int fun(int[] coins, int i, int amount, int[][] dp) {

        // Success: exact amount formed
        if (amount == 0) {
            return 0;
        }

        // no amt formed + saare coin khatm hogye
        if (i == coins.length) {
            return INF;
        }

        if(dp[i][amount]!=-1) return dp[i][amount];  //heart of memoization

        int include = INF;        
        int exclude = fun(coins, i + 1, amount, dp);

        // Include current coin if it fits
        if (coins[i] <= amount) {
            int inc1 = fun(coins, i, amount - coins[i], dp);

            if(inc1 != INF)
              include = 1 + inc1;
        }

        return dp[i][amount] = Math.min(include, exclude);
    }
}






/*
dp revision, 5 dec 2026

Is poore code ki thinking:
1. Amount complete ho gaya? Zero additional coins.
2. Coins khatam ho gaye? Impossible.
3. Current coin include kar sakte hain? Try karo.
4. Current coin exclude kar sakte hain? Try karo.
5. Minimum coins wala answer select karo.
6. Calculated state ko memoize karo.

*/