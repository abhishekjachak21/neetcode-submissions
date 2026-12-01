class Solution {
    public int numDecodings(String s) {

        int n = s.length();
        int[] dp = new int[n]; 
        Arrays.fill(dp, -1);

        return fun(s, 0, dp);
    }

    private int fun(String s, int i, int[] dp) {

        // Base cases
        if(i == s.length()) return 1;

        if(s.charAt(i) == '0') return 0;

        if(dp[i] != -1) return dp[i];

        // Choice 1: Single digit
        int one = fun(s, i+1, dp);

        // Choice 2: Double digit
        int two = 0;

        if(i+2 <= s.length()) {

            int num = Integer.parseInt(s.substring(i, i+2));

            if(num >= 10 && num <= 26) {
                two = fun(s, i+2, dp);
            }
        }

        return dp[i] = one + two;
    }
}

//this example showed me that fun ke andar length pass krna compulsory ni h
//1 dec 2026

//Single digit mein sirf '0' ko reject karna hai, jabki double digit mein range check karni hai.