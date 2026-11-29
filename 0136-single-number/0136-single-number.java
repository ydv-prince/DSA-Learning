class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;

        for(int num : nums){
            // Duplicate numbers will cancel out (n ^ n = 0)
            // The single number will remain (0 ^ n = n)
            result ^= num;
        }

        return result;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna