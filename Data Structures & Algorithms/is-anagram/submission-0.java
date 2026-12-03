class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
            return false;
        HashMap<Character, Integer> hs = new HashMap<>();
        HashMap<Character, Integer> ht = new HashMap<>();
        for(int i = 0; i < t.length(); i++){
            Character c = s.charAt(i);
            Character c1 = t.charAt(i);
            Integer val = hs.get(c);
            Integer val1 = ht.get(c1);
            
            hs.put(c, hs.getOrDefault(s.charAt(i), 0) + 1);
            ht.put(c1, ht.getOrDefault(t.charAt(i), 0) + 1);
            
        }
        return hs.equals(ht);
    }
}
