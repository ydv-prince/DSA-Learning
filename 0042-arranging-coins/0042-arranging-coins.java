class Solution {
    public int arrangeCoins(int n) {
        long left = 0;
        long right = n;

        while(left <= right){
            long mid = left + (right - left) / 2;

             // Coins required to complete mid rows
            long coins = mid * (mid + 1) / 2;


            if (coins == n) {
                return (int) mid;
            }
            else if (coins < n) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return (int) right;
    }
}

// Mathmetical approach: return (int) ((Math.sqrt(8.0 * n + 1) - 1) / 2);

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna