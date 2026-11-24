class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for(char c : s.toCharArray()){
            if(c == '(' || c == '[' || c == '{'){
                stack.push(c);
            }else{
                if(stack.isEmpty()) return false;
                if(c == ')' && stack.peek() == '('){
                    stack.poll();
                }else if( c == ']'&& stack.peek() == '['){
                    stack.poll();
                }else if(c == '}'&& stack.peek() == '{'){
                    stack.poll();
                }else 
                    return false;
            }
        }
        return stack.isEmpty();
    }
}
