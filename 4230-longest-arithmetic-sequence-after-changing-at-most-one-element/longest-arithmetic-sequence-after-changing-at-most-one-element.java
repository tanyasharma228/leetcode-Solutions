class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            left[i] = 2;

            if (i >= 2 &&
                nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n &&
                nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }
          int ans = Math.max(left[n - 2], right[1]) + 1;
        for (int i = 1; i < n - 1; i++) {
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);
            int diff = nums[i + 1] - nums[i - 1];

            if (diff % 2 == 0) {
                diff /= 2;

                int a = 1;
                int b = 1;

                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == diff) {
                    a = left[i - 1];
                }

                if (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == diff) {
                    b = right[i + 1];
                }

                ans = Math.max(ans, a + b + 1);
            }
        }

        return ans;
    }
}