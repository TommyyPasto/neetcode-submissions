class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
            return false;

        Map<Character, Integer> map = new HashMap<>();
        //char[] arr = s.toCharArray();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(map.containsKey(c)){
                int count = map.get(c);
                map.replace(c, ++count);
            }
            else{
                map.put(c, 1);
            }     
        }

        for(int i = 0; i < t.length(); i++){
            char c = t.charAt(i);
            if(map.containsKey(c) == false){
                return false;
            }
            int count = map.get(c)-1;
            if(count < 0){
                return false;
            }
            map.replace(c, count);
        }
        return true;
    }
}
