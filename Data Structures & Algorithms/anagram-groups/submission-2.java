class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String s : strs){
            int[] count = new int[26];
            for(char c : s.toCharArray()){
                count[c - 'a']++;
            }
            String string = Arrays.toString(count);
            map.putIfAbsent(string, new ArrayList<>());
            map.get(string).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
