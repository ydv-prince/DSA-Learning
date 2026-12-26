class Solution {
    public String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        
        for(int i=0; i<words.length; i++){
            words[i] = new StringBuilder(words[i]).reverse().toString();
        }
        
        return String.join(" ", words);
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna