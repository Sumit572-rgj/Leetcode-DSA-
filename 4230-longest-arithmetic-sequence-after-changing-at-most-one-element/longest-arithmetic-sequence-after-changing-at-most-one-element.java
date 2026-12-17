
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        int[] ld = new int[n];
        int[] rd = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            ld[i] = nums[i] - nums[i - 1];

            if (i >= 2 && ld[i] == ld[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            rd[i] = nums[i + 1] - nums[i];

            if (i + 2 < n && rd[i] == rd[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            if (i > 0 && i + 1 < n) {
                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {
                    int d = diff / 2;

                    int l = 1;
                    int r = 1;

                    if (i >= 2 && nums[i - 1] - nums[i - 2] == d) {
                        l = left[i - 1];
                    }

                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                        r = right[i + 1];
                    }

                    ans = Math.max(ans, l + 1 + r);
                }
            }
        }

        return Math.min(ans, n);
    }
}