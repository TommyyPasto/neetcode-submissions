class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;

        Set<Character> set = new HashSet<>();
        int start = 0;

        for(int i = 0; i < s.length(); i++){
            
            while(i < s.length() && !set.contains(s.charAt(i))){
                set.add(s.charAt(i));
                i++;
            }

            if(maxLength < (i - start)){
                maxLength = i - start;
            }

            if(i == s.length()) break;

            while(s.charAt(start) != (s.charAt(i))){
                set.remove(s.charAt(start));
                start++;
            }
            start++;

           

            
            
        }

        return maxLength;
        
    }
}
