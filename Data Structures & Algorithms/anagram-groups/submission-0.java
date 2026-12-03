class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String s : strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String sortedString = String.valueOf(arr);
            map.putIfAbsent(sortedString, new ArrayList<String>());
            map.get(sortedString).add(s);
        }
        return new ArrayList<>(map.values());
        /*List<List<String>> anagramsGroups = new ArrayList<>();
        for(String s : map.keySet()){            
            anagramsGroups.add(map.get(s));
        }
        return anagramsGroups;*/
    }
}
