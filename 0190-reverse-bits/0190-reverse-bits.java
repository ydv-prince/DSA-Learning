class Solution {
    public int reverseBits(int n) {
        int result = 0;

        for(int pos=0; pos<=32 && n != 0; pos++){
            // Extract the LSB from n
            int currBit = n & 1;

            // Place the extracted bit at (31 - bitPosition)
            result |= currBit << (31 - pos);

            // Shifts the binary bits of n to the right by 1 position,
            // fills the leftmost bit with 0, and assigns the new value back to n.
            // Right shift n by 1 position
            n >>>= 1;
        }
 
        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna