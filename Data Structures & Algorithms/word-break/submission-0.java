class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        
        Boolean[] dp = new Boolean[s.length()];

        return fun(s, wordDict, 0, dp);
    }

    Boolean fun(String s, List<String> wordDict, int i, Boolean[] dp){

      if(i == s.length()) return true;

      if(dp[i]!=null) return dp[i];

      for(int j=i; j<s.length(); j++){  //j == ending index, i = starting index

        String word = s.substring(i, j+1); //ending index is exclusive thats why j+1
       
        if(wordDict.contains(word)){
          
           if(fun(s, wordDict, j+1, dp)){
              dp[i] = true;
              return true;
           }
            
        }

      }

      return dp[i] = false;

    }
}



/*
finally solved, on 4 dec 2026, 12.19pm, CG u32f, bless me!

Har step ka logic
- if(i == s.length()) return true; → Poori string successfully valid words mein partition ho gayi.
- for(int j = i; j < s.length(); j++) → Current index se saare possible partitions try karo.
- s.substring(i, j+1) → Current partition nikalo.
- wordDict.contains(word) → Check karo ki current word dictionary mein hai ya nahi.
- fun(s, wordDict, j+1) → Remaining string ko partition karna possible hai ya nahi.
- return false → Saare possible partitions try karne ke baad bhi koi valid combination nahi mila.

*/