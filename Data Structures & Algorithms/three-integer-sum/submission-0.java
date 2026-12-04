class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> returnVal = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int left = i + 1;                 // CHANGED: declared here
            int right = nums.length - 1;      // CHANGED: reset here, per i

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum > 0) {
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    returnVal.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;                 
                    right--;                  
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;               
                    }
                }
            }
        }
        return returnVal;
    }
}