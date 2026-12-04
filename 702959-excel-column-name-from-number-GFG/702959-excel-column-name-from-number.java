class Solution {
    public String colName(int n) {
        StringBuilder result = new StringBuilder();
        
        while(n != 0){
            n--;
            char currChar = (char)('A' + n%26);
            result.append(currChar);
            
            n /= 26;
        }
        
        return result.reverse().toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna