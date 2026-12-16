class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n == 1) return 1;
        
        // left[i] = longest non-decreasing ending at i
        int[] left = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i-1]) {
                left[i] = left[i-1] + 1;
            } else {
                left[i] = 1;
            }
        }
        
        // right[i] = longest non-decreasing starting at i
        int[] right = new int[n];
        right[n-1] = 1;
        for (int i = n-2; i >= 0; i--) {
            if (nums[i] <= nums[i+1]) {
                right[i] = right[i+1] + 1;
            } else {
                right[i] = 1;
            }
        }
        
        int ans = Math.min(n, 2); // minimum case
        
        for (int i = 0; i < n; i++) {
            // Case 1: Replace nums[i] to connect left and right
            if (i > 0 && i < n-1 && nums[i-1] <= nums[i+1]) {
                ans = Math.max(ans, left[i-1] + 1 + right[i+1]);
            }
            
            // Case 2: Replace nums[i], extend only left
            if (i > 0) {
                ans = Math.max(ans, left[i-1] + 1);
            }
            
            // Case 3: Replace nums[i], extend only right
            if (i < n-1) {
                ans = Math.max(ans, right[i+1] + 1);
            }
        }
        
        return ans;
    }
}