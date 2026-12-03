class Solution {
    public int[] productExceptSelf(int[] nums) {
        int countZeros = 0;
        int totProduct = 1;
        for(int n : nums){
            if(n == 0){
                countZeros ++;
            }else{
                totProduct *= n;
            }
        }

        int[] res = new int[nums.length];
        if(countZeros > 1){
            for(int i = 0;  i < res.length; i++)
                res[i] = 0;
            
        }else
        {
            for(int i = 0; i < res.length; i++){
                int div;
                if(nums[i] == 0){
                    div = totProduct;
                } else {
                    div = (countZeros == 1) ? 0 : totProduct / nums[i];
                }
                res[i] = div;
            }
        }

        return res;
    }
}  
