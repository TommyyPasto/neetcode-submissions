class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        
        int l = 0;
        int r = heights.length-1;
        
        while(l < r){
            int val = min(heights[l], heights[r]) * (r - l);
            //System.out.println(val);
            if(val > max){
                max = val;
            }
            if(heights[l] > heights[r]){
                r--;
            }else{
                l++;
            }
        }
        
        return max;
    }
}

int min(int n1, int n2){
    return (n1 < n2) ? n1 : n2;
}
