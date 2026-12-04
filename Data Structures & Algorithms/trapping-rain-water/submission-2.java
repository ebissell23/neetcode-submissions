class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        // tallest bar from 0 up to i
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }

        // tallest bar from i to the end
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        // same formula as your brute force
        int totalTrapped = 0;
        for (int i = 0; i < n; i++) {
            totalTrapped += Math.min(leftMax[i], rightMax[i]) - height[i];
        }
        return totalTrapped;
    }
}
