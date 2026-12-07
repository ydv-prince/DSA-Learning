class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();

        for (int i = 0; i <= rowIndex; i++) {
            row.add(1);
        }

        for (int currRow = 2; currRow <= rowIndex; currRow++) {
            for (int pos = currRow - 1; pos > 0; pos--) {
                row.set(pos, row.get(pos) + row.get(pos - 1));
            }
        }

        return row;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna