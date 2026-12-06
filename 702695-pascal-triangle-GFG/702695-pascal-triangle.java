class Solution {
    ArrayList<Integer> nthRowOfPascalTriangle(int n) {
        List<List<Integer>> pascalTriangle = new ArrayList<>();

        // First row - always [1]
        pascalTriangle.add(new ArrayList<>(List.of(1)));

        // Generate rows until the nth row
        for (int rowIdx = 0; rowIdx < n - 1; rowIdx++) {

            // Create the current row
            List<Integer> currRow = new ArrayList<>();
            currRow.add(1);

            // Get the previous row
            List<Integer> prevRow = pascalTriangle.get(rowIdx);

            // Calculate middle elements
            for (int colIdx = 1; colIdx < prevRow.size(); colIdx++) {

                int sum = prevRow.get(colIdx - 1) + prevRow.get(colIdx);

                currRow.add(sum);
            }

            // Last element is always 1
            currRow.add(1);

            // Store the generated row
            pascalTriangle.add(currRow);
        }

        // Return only the nth row (index n-1)
        return new ArrayList<>(pascalTriangle.get(n - 1));
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna