class Solution {
    public int getSum(int a, int b) {
        // No carry left, return the result
        if (b == 0) {
            return a;
        }

        // XOR gives the sum without carry bits
        int sum = a ^ b;

        // AND followed by left shift gives the carry bits
        int carry = (a & b) << 1;

        // Recursively add the sum and carry
        return getSum(sum, carry);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna