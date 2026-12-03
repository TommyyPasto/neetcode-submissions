class Solution {
    public boolean hasDuplicate(int[] nums) {
        Hashtable<Integer,Integer> hash_counter = new Hashtable<>();
        for(int num:nums){
            if(hash_counter.containsKey(num))
                return true;
            hash_counter.put(num, 0);
        }
        return false;
    }
}