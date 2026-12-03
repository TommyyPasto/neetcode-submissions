class Solution {
    public int trap(int[] height) {
        if (height.length == 0) return 0;
        int ind = 0;
        while(height[ind] == 0){
            ind++;
            if(ind >= height.length) return 0;
        }
        

        int totalArea = 0;
        int i;
        
        int maxIdx = ind;
        for (int k = ind; k < height.length; k++) {
            if (height[k] > height[maxIdx]) maxIdx = k;
        }

        for(i = ind; i < maxIdx; i++){
            
            int sub = 0;
            int dist = 0;
            
            int left = height[i];

            if(height[i] <= height[i+1])
                continue;

            int index = i+1;
            if(index == height.length) break;
            
            while(height[index] < left){
                sub += height[index];
                dist++;
                index++;
                if(index == height.length) break;
            }

            if(index == height.length) break;

            i = index-1;
             
            totalArea += (Math.min(height[index], left) * dist) - sub;

        }
        

        for(int j = height.length-1; j > maxIdx; j--){
            
            int sub = 0;
            int dist = 0;
            
            int right = height[j];

            if(height[j] <= height[j-1])
                continue;

            int index = j-1;
            
            while(height[index] < right){
                sub += height[index];
                dist++;
                index--;
                if(index < maxIdx) break;
            }

            j = index+1;
            
             
            totalArea += (Math.min(height[index], right) * dist) - sub;

        }

        return totalArea;
    }
}