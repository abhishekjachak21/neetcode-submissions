class Solution {
    public int subarraySum(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int num : nums) {

            // 1. Calculate current prefix sum
            sum += num;

            // 2. Find required old prefix sum
            int required = sum - k;

            // 3. Count valid subarrays
            count += map.getOrDefault(required, 0);

            // 4. Store current prefix sum
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}



/* 28 november 2026, 5pm to 9.20pm, CG U32F
bro its really confusing and frustrating question. seemed simple.
but it was time taking. took 4hrs. shittt, fokat ka isko open kiya.

Question bol raha hai ki is array mein jitne bhi continuous tukde hain, unmein se kitne tukdon ka sum exactly 3 hai? (given k = 3)
Bas itna hi.


Universal Prefix Sum + HashMap Template

map.put(0, 1);

for (int num : nums) {

    sum += num;                              // Calculate
    int required = sum - k;                  // Derive
    count += map.getOrDefault(required, 0);  // Search
    map.put(sum, map.getOrDefault(sum, 0)+1); // Store
}

*/