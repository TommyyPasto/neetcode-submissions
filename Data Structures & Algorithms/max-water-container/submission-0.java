class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        for(int i = 0; i < heights.length; i++){
            int l = i+1;
            int r = heights.length;
            if(l == r) return max;
            while(l < r){
                int val = min(heights[i], heights[l]) * (l-i);
                //System.out.println(val);
                if(val > max){
                    max = val;
                }
                l++;
            }
        }
        return max;
    }
}

int min(int n1, int n2){
    return (n1 < n2) ? n1 : n2;
}
