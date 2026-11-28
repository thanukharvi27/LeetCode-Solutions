class Solution {
    public long GCD(long a, long b) {
        if (a == 0) {
            return b;
        }
        return GCD(b % a, a);
    }

    public int maxLength(int[] nums) {
        int n = nums.length;
        int maxlen = 0;

        for (int i = 0; i < n; i++) {
            long prod = nums[i];
            long g = nums[i];
            long lcm = nums[i];

            maxlen = Math.max(maxlen, 1);

            for (int j = i + 1; j < n; j++) {
                prod *= nums[j];

                g = GCD(g, nums[j]);

                lcm = (lcm * nums[j]) / GCD(lcm, nums[j]);

                if (prod != lcm * g) {
                    break;
                }

                maxlen = Math.max(maxlen, j - i + 1);
            }
        }

        return maxlen;
    }
}