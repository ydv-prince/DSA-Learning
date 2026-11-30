class Solution {
    public int singleNumber(int[] nums) {
        int bit = 0;
        int totalBit = 32;

        // How many numbers have a 1 at the current bit position
        for(int pos=0; pos<totalBit; pos++){
            int bitCount = 0;

            for(int num : nums){
                bitCount += (num >> pos) & 1;
            }

            // bitCount divisible by 3: 0 else: 1
            bitCount %= 3;

            // Set the bit at the current position in the result if count is 1
            bit |= (bitCount << pos);
        }

        return bit;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna