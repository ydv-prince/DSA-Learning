class Solution {
    public int bulbSwitch(int n) {
        /**
        a bulb ends up ON if and only if it's toggled an odd number of times

        divisors come in pairs. For 12: (1,12), (2,6), (3,4) - an even count.

        16: (1,16), (2,8), (4,4). Wait - the divisor 4 pairs with itself! So we actually have divisors 1, 2, 4, 8, 16 - (5)an odd count

        Therefore, only bulbs at positions that are perfect squares - ON.

        The question becomes: how many perfect squares are there from 1 to n?
        **/
        return (int) Math.sqrt(n);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna