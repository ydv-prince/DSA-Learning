class Solution {
    static int nthFibonacci(int n) {
        int prev = 0;
        int curr = 1;

        while(n > 0){
            int next = prev + curr;
            prev = curr;
            curr = next;
            n--;
        }

        return prev;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna