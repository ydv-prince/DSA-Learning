class Solution {
    public static int nthTribonacci(int n) {
        int first = 0;
        int second = 1;
        int third = 1;

        while(n>0){
            int next = first + second + third;
            first = second;
            second = third;
            third = next;

            n--;
       }

        return first;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna