class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        // 1 loop: O(n)
        // hashmap has constant time lookup, so we will store
        // the values in a hashmap so we have a linear runtime
        for (int i = 0; i < nums.length; i++){
            int complement = target - nums[i];

            // here, we check if the hashmap contains whatever
            // whatever we calculate to be the complement is
            // if its not the complement 
            if (map.containsKey(complement)){
                return new int[] {map.get(complement), i};
            }
            
            
            map.put(nums[i], i);
        }
        return new int[] {};
    }
}
