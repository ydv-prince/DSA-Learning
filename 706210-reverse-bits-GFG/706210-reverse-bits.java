class Solution {
    public int reverseBits(int n) {
        int result = 0;

        while (n != 0) {

            // Extract the rightmost bit
            int currBit = n & 1;

            // Shift result left to make space for the next bit
            result <<= 1;

            // Add the extracted bit to result
            result |= currBit;

            // Remove the processed bit from n
            n >>= 1;
        }

        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna