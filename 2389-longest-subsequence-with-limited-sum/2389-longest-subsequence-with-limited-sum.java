class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        Arrays.sort(nums);
        int m = nums.length;
        int[] prefix = new int[m];
        prefix[0] = nums[0];
        for (int i = 1; i < m; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        int n = queries.length;
        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            int idx = Arrays.binarySearch(prefix, queries[i]);
            if (idx >= 0) {
                ans[i] = idx + 1;
            } else {
                ans[i] = -idx - 1;
            }
        }
        return ans;
    }
}