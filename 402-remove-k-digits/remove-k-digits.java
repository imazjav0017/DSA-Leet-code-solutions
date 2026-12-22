class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character>stack=new ArrayDeque<>();
        for(char c:num.toCharArray()){
            while(!stack.isEmpty() && k>0 && c<stack.peek()){
                k--;
                stack.pop();
            }
            stack.push(c);
        }
        while(k>0 && !stack.isEmpty()){
            stack.pop();
            k--;
        }
        StringBuilder sb=new StringBuilder();
        while(!stack.isEmpty() && stack.peekLast()=='0'){
            stack.removeLast();
        }
        if(stack.isEmpty())sb.append("0");
        while(!stack.isEmpty()){
            sb.append(stack.removeLast());
        }
        return sb.toString();
    }
}