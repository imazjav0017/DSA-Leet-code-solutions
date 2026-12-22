class Solution {
    public String simplifyPath(String path) {
        String[]arr=path.split("/");
        Deque<String>stack=new ArrayDeque<>();
        for(String i:arr){
            if(!i.equals("") && !i.equals(".") && !i.equals("..")){
                stack.push(i);
            }
            if(i.equals("..") && !stack.isEmpty()) stack.pop();
        }
        StringBuilder sb=new StringBuilder();
        if(stack.isEmpty())sb.append("/");
        while(!stack.isEmpty()){
            sb.append("/").append(stack.removeLast());
        }
        return sb.toString();
    }
}