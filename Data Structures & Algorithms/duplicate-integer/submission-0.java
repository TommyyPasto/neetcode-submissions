class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap hm = new HashMap<Integer, Integer>();
        for(int i = 0, j = (nums.length-1); i<(nums.length/2) && j>=(nums.length/2); i++, j--){
            if(hm.put(nums[i], "1") != null || hm.put(nums[j], "1") != null){
                return true;
            }
        }
        return false;
    }
}
