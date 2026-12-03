class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        Map<Character, Character> map = new HashMap<>();

        //(->), [->], {->}
        map.put(')', '(');
        map.put(']', '[');
        map.put('}', '{');

        for(Character c : s.toCharArray()){
            if(c == '(' || c == '['|| c == '{'){
                stack.add(c);
            }
            else {
                if(stack.isEmpty())
                    return false;
                if(!(stack.pop() == map.get(c))){
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
