class Solution {
    public boolean checkDuplicates(int arr[]) {
        HashSet<Integer> count = new HashSet<>();
        for(int num : arr){
            if(count.contains(num)){
                return true;
            }
            count.add(num);
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna