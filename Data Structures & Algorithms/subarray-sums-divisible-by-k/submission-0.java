class Solution {
    public int subarraysDivByK(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {

            prefixSum += num;

            int rem = prefixSum % k;

            if (rem < 0) { //imp step of code
                rem += k;
            }
            
            if(map.containsKey(rem))
             count += map.get(rem);

            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }

        return count;
    }
}



/*
8/dec, 9/dec/2026 .. it was tough, but necessary

why we normalised rem??
Negative remainder ko positive banane se hum equivalent remainders ko ek consistent format mein compare kar sakte hain.

Remember the key distinction:
- LC 525 → Store first index to maximize length.
- LC 560 → Store frequency to count subarrays with sum K.
- LC 974 → Store frequency of remainders to count divisible subarrays.

*/