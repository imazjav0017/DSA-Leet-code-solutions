class Solution {
    boolean isOperand(String s){
        return "+".equals(s) || "-".equals(s) || "*".equals(s) || "/".equals(s);
    }
    public int evalRPN(String[] tokens) {
        Deque<Integer>stack=new ArrayDeque<>();
        for(String s:tokens){
            if(!isOperand(s)){
                stack.push(Integer.parseInt(s));
            }
            else{
                int b=stack.pop(),a=stack.pop();
                switch(s){
                    case "+":
                        stack.push(a+b);
                        break;
                    case "-":
                        stack.push(a-b);
                        break;
                    case "*":
                        stack.push(a*b);
                        break;
                    case "/":
                        stack.push(a/b);
                        break;
                }
            }
        }
        return stack.pop();
    }
}