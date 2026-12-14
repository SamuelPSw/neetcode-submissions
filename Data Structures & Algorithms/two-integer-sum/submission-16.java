class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        // Will store the value as a index
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        // put array indices inside the hashmap
        for (int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++){
            // for each array index, calculate its complement
            int complement = target - nums[i];
            // check if the map contains the complement, if it does, get it
            if (map.containsKey(complement) && map.get(complement) != i){
                return new int[] {i, map.get(complement)};
            }
        }
        return new int[] {};
    }
}
