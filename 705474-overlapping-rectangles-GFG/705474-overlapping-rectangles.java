class Solution {
    public boolean doOverlap(int l1[], int r1[], int l2[], int r2[]) {
        //Horizontal Sepration
        if(l1[0] > r2[0] || l2[0] > r1[0]){
            return false;
        }
        
        //Vertical Sepration
        if(l1[1] < r2[1] || l2[1] < r1[1]){
            return false;
        }
        
        return true;
    }
};

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna