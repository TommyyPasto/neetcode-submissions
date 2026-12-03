class MinStack {
    private Stack<Integer> min;
    private Stack<Integer> stack;

    public MinStack() {
        min = new Stack<Integer>();;
        stack = new Stack<Integer>();
    }
    
    public void push(int val) {
        
        stack.push(val);
        if(min.isEmpty() || min.peek() >= val){
            System.out.println("val: "  + val);
            min.push(val);
        }
    }
    
    public void pop() {
        int val = stack.pop();
        if(val == min.peek())
            min.pop();
    }
    
    public int top() {
        return (stack.isEmpty()) ? null : stack.peek();    
    }
    
    public int getMin() {
        return (min.isEmpty()) ? null : min.peek();
    }
}
