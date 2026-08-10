class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        for(int i = 0; i <= nums.length-1; i++){
            int needed = nums[i];
            if(seen.containsKey(needed)) return true;
            seen.put(nums[i], i);
        }
        return false;
    }
}