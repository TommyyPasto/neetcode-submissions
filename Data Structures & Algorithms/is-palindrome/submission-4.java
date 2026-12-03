class Solution {
    public boolean isPalindrome(String s) {
        int stringLength = s.length();
        int i = 0;
        int j = stringLength-1;
        String string = s.toLowerCase();
        char[] arr = string.toCharArray();
        while(i < j){
            System.out.println("(" + arr[i] + ", " + arr[j] + ")");
            while(i < j && !alphaNum(arr[i])){
                i++;
            }

            while(i < j && !alphaNum(arr[j])){
                j--;
            }

            char c1 = arr[i];
            char c2 = arr[j];

            

            if(c1 != c2){
                return false;
            }
            i++;
            j--;
        }    

        return true;
    }
}


public boolean alphaNum(char c) {
        return (c >= 'A' && c <= 'Z' ||
                c >= 'a' && c <= 'z' ||
                c >= '0' && c <= '9');
    }
