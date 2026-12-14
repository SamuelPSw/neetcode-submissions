class Solution {
    public int[] twoSum(int[] nums, int target) {
        // iterate through each index of the array
        for (int i = 0; i < nums.length; i++){
            // iterate at that index, through the other indexes
            for (int j = i + 1; j < nums.length; j++){
                // if the value at index i and the value at index j add
                // to the target, return the two indices
                if (target == nums[i] + nums[j]){
                    return new int[] {i, j};
                }
            }
        }
        // else, return a empty array
        return new int[] {};
    }
}
