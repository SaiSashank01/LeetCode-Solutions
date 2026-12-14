class Solution {
    public int[] getConcatenation(int[] nums) {
         int n = nums.length();
         int[] res = new int[2 * n];
        for(int i = 0;i < n; i++)
        {
            res[i] = nums[i];
            res[i+n] = nums[i];
        }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna