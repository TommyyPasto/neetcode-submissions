class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        Set<String> set = new HashSet<String>(4);

        set.add("+");
        set.add("-");
        set.add("*");
        set.add("/");

        for(String s : tokens){
            if(s.equals("+")){
                int n1 = stack.pop();
                int n2 = stack.pop();
                stack.push(n1+n2);
            }
            else if(s.equals("-")){
                int n1 = stack.pop();
                int n2 = stack.pop();
                stack.push(n2-n1);
            }
            else if(s.equals("*")){
                int n1 = stack.pop();
                int n2 = stack.pop();
                stack.push(n1*n2);
            }
            else if(s.equals("/")){
                int n1 = stack.pop();
                int n2 = stack.pop();
                stack.push(n2/n1);
                
            }else{
                stack.push(Integer.parseInt(s));
            }
        }
        return stack.pop();
    }
}
