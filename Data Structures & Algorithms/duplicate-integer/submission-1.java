class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> hs = new HashSet<>();
        for(int i = 0, j = (nums.length-1); i<(nums.length/2) && j>=(nums.length/2); i++, j--){
            if(hs.contains(nums[i])){
                return true;
            }else{
                hs.add(nums[i]);
            }
            if(hs.contains(nums[j])){
                return true;
            }else{
                hs.add(nums[j]);
            }
        }
        return false;
    }
}
