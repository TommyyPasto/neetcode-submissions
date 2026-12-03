class Solution {
    public int characterReplacement(String s, int k) {
        // XYYX and k=2       ->       YYYY or XXXX
        // AAABABB and k=1    ->       AAAAABB

        // XYYX and k=2       ->       *-XYYX   *X-YYX 


        Map<Character, Integer> map = new HashMap<>();
        
        int maxLength = 0;

        int l = 0;
        
        int maxf = 0;

        for(int r = 0; r < s.length(); r++){
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) + 1);
            maxf = Math.max(maxf, map.get(s.charAt(r)));

            while((r - l + 1) - maxf > k){
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                l++;
            }
            maxLength = Math.max(maxLength, r - l + 1);
            
        }

        return maxLength;
    }
}
