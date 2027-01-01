class Solution {
    public boolean isBoomerang(int[][] points) {
        // Mathematically, points to be boomerang: (y2 - y1)/(x2 - x1) ≠ (y3 - y2)/(x3 - x2)
        // To avoid division by Zero: (y2 - y1) * (x3 - x2) ≠ (y3 - y2) * (x2 - x1)

        // coordinates of three points
        int x1 = points[0][0];
        int y1 = points[0][1];

        int x2 = points[1][0];
        int y2 = points[1][1];

        int x3 = points[2][0];
        int y3 = points[2][1];

        return (y2 - y1) * (x3 - x2) != (y3 - y2) * (x2 - x1);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna