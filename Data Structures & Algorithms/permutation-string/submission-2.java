class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;

        int[] count = new int[26];

        // conta caratteri di s1
        for (char c : s1.toCharArray()) {
            count[c - 'a']++;
        }

        int l = 0;

        for (int r = 0; r < s2.length(); r++) {
            char rc = s2.charAt(r);
            count[rc - 'a']--;

            while (count[rc - 'a'] < 0) {
                char lc = s2.charAt(l);
                count[lc - 'a']++;
                l++;
            }

            // se la finestra ha lunghezza s1 → trovata permutazione
            if (r - l + 1 == s1.length()) {
                return true;
            }
        }

        return false;
    }
}
