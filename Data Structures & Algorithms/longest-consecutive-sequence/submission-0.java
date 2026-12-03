class Solution {
    public int longestConsecutive(int[] nums) {
        Map<Integer, Boolean> set = new HashMap<>();
        for(int n:nums){
            set.put(n, true);
        }

        int longestSeq = 0;
        Set<Integer> keys = new HashSet<>(set.keySet());
        for(Integer num : keys){
            if(set.get(num) == false)
                continue;

            Integer temp = num;
            int seqLength = 1;
            while(set.containsKey(temp-1) && set.get(temp-1) == true){
                seqLength++;
                temp = temp-1;
                set.put(temp, false);
            }
            temp = num;
            while(set.containsKey(temp+1) && set.get(temp+1) == true){
                seqLength++;
                temp = temp+1;
                set.put(temp, false); 
            }

            if(longestSeq < seqLength){
                longestSeq = seqLength;
            }
            
        }

        return longestSeq;

    }
}