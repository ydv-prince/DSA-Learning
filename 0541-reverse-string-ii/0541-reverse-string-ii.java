class Solution {
    public String reverseStr(String s, int k) {
        // Convert string to character array for in-place modification
        char[] charArray = s.toCharArray();
        int length = charArray.length;

        for(int i=0; i<length; i+=k*2){
            //range to reverse
            int left = i;
            int right = Math.min(i+k-1, length-1);


            while(left < right){
                char temp = charArray[left];
                charArray[left] = charArray[right];
                charArray[right] = temp;

                left++;
                right--; 
            }
        }

        return new String(charArray);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna