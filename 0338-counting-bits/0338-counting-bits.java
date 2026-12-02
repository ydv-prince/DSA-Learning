class Solution {
    public int[] countBits(int n) {
        int[] noOfBits = new int[n+1];
        for(int i=0; i<=n; i++){
            noOfBits[i] = hammingWeight(i);
        }
        return noOfBits;
    }
    private int hammingWeight(int n) {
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