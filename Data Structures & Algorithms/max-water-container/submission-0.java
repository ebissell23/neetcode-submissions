class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length-1;
        int currMax = 0;

        while(left<right){
            int smallerIndex = 0;
            int largerIndex = 0;
            if(heights[left] > heights[right]){
                smallerIndex = right;
                largerIndex = left;
            }
            else{
                smallerIndex = left;
                largerIndex=right;
            }
            if((right - left )* heights[smallerIndex] > currMax){
                currMax = (right - left) * heights[smallerIndex];
            }
            if(heights[left] > heights[right]){
                right--;
            }
            else{
                left++;
            }

        }


        return currMax;
    }
}
