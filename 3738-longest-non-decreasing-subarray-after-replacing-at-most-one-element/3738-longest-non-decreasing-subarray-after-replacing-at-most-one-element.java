class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int ans = 1;
        int prev = 0;
        int curr = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                curr++;
            } else {
                prev = curr;
                curr = 1;
            }

            ans = Math.max(ans, Math.min(n, curr + 1));

            if (prev > 0) {
                int j = i - curr + 1;

                if (j >= 2 && nums[j - 2] <= nums[j])
                    ans = Math.max(ans, prev + curr);

                if (curr >= 2 && nums[j - 1] <= nums[j + 1])
                    ans = Math.max(ans, prev + curr);
            }
        }

        return ans;
    }
}