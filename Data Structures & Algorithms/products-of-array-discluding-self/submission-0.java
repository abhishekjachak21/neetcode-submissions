class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] res = new int[n];

        // Prefix Product
    res[0] = 1;
        for(int i = 1; i<n; i++){
            res[i] = res[i-1]*nums[i-1];
        }

        // Suffix Product
    int suffix = 1;
        for(int i = n-1; i>=0; i--){
            res[i] = suffix*res[i];
            suffix = suffix*nums[i];
        }

    return res;
 
    }
}

/* 10-12-2026, kuch tough ni tha. thanks risingbrain utube channel
- res[] → Pehle Left product, baad mein Final answer.
- suffix → Right product maintain karta hai.

- res[] allowed hai, kyunki ye output array hai.
- suffix allowed hai, kyunki ye sirf ek variable hai.
- Separate ps[] aur ss[] arrays nahi banane.
*/