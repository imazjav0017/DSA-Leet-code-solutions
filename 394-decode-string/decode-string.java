class Solution {
    public String decodeString(String s) {
        Deque<StringBuilder>stack=new ArrayDeque<>();
        Deque<Integer>numStack=new ArrayDeque<>();
        int num=0;
        StringBuilder curr=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                num=num*10+(c-'0');
            }
            else if(c=='['){
                numStack.push(num);
                num=0;
                stack.push(curr);
                curr=new StringBuilder();
            }
            else if(c==']'){
                StringBuilder prev=stack.pop();
                int count=numStack.pop();
                for(int x=0;x<count;x++){
                    prev.append(curr);
                }
                curr=prev;
            }
            else{
                curr.append(c);
            }
        }
        return curr.toString();
    }
}