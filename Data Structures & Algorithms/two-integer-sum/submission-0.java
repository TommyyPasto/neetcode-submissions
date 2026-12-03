class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] values = new int[2];
        for(int i=0; i<nums.length; i++){
            int num = nums[i];
            if(map.containsKey(target - num)){
                values[0]=map.get(target-num);
                values[1]=i;
                return values;
            }
            map.put(num, i);
        }
        return values;
    }
}
