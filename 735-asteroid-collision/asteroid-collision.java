class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer>stack=new ArrayDeque<>();
        int n=asteroids.length;
        for(int i=0;i<n;i++){
            boolean isAlive=true;
            while(!stack.isEmpty() && isAlive && stack.peek()>0 && asteroids[i]<0){
                if(Math.abs(asteroids[i])>stack.peek()){
                    stack.pop();
                }
                else if(Math.abs(asteroids[i])==stack.peek()){
                    stack.pop();
                    isAlive=false;
                }
                else{
                    isAlive=false;
                }
            }
            if(isAlive){
                stack.push(asteroids[i]);
            }
        }
        int[]res=new int[stack.size()];
        int i=0;
        while(!stack.isEmpty()){
            res[i++]=stack.removeLast();
        }
        return res;
    }
}