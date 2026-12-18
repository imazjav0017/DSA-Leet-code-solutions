class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer>stack=new ArrayDeque<>();
        int n=temperatures.length;
        int[]res=new int[n];
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && temperatures[stack.peek()]<temperatures[i]){
                int idx=stack.pop();
                res[idx]=i-idx;
            }
            stack.push(i);
        }
        return res;
    }
}