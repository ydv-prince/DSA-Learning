class Solution {
    public int findWinner(int[] arr) {
        int res = 0;

        for (int i = 0; i < arr.length; i++){
            res ^= arr[i];
        }

        //Player 1 is winner
        if (res == 0 || arr.length % 2 == 0){
            return 1;
        }

        //Player 2 is winner
        else{
            return 2;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna