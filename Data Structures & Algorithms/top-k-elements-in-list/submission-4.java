class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //System.out.println();
        List<Integer>[] freq = new List[nums.length + 1];
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < freq.length; i++){
            freq[i] = new ArrayList<Integer>();
        }

        for(int num : nums){
            map.put(num, map.getOrDefault(num,0)+1);
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            freq[entry.getValue()].add(entry.getKey());
        }

        int[] res = new int[k];
        int pos = 0;

        for(int i = freq.length - 1; i > 0 && pos < k; i--){
            for(int n : freq[i]){
                res[pos++] = n;
                if(pos == k){
                    return res;
                }
            }
        }
        return res;

    }
}
