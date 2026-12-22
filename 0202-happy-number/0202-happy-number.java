class Solution {
    public boolean isHappy(int n) {
        int sw = n;
        int fst = n;
        do {
            sw = getNext(sw);
            fst = getNext(getNext(fst));
        } while (sw != fst);
        return sw == 1;
    }

    public int getNext(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna