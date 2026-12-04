class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder result = new StringBuilder();

        while(columnNumber != 0){
            // For 0-indexed for modulo operation
            columnNumber--;

            // Get the current digit (0-25) and convert to letter (A-Z)
            // columnNumber % 26 gives us the rightmost digit in base-26
            char currChar = (char) ('A' + columnNumber % 26);
            result.append(currChar);

            columnNumber /= 26;
        }

        return result.reverse().toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna