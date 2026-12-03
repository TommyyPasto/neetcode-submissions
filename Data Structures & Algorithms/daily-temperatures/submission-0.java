class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        if(temperatures == null) return null;
        int max = temperatures[0];
        Stack<Integer> stack = new Stack<>();
        stack.push(0);

        int[] res = new int[temperatures.length];
        for(int val:res){
            val = 0;
        }

        for(int i = 1; i < temperatures.length; i++){
            if(temperatures[i] > temperatures[stack.peek()]){
                while(!(stack.isEmpty()) &&temperatures[stack.peek()] < temperatures[i]){
                    int ind = stack.pop();
                    res[ind] = i - ind;
                }
            }
            stack.push(i);
        }

        return res;

    }
}
