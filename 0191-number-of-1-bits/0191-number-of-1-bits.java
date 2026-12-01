class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        while(n != 0){
            // AND operation between n and n - 1 effectively removes that rightmost 1
            n &= n-1;
            count++;
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna