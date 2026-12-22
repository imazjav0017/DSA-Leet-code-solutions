class Solution {
    public int sumSubarrayMins(int[] arr) {
        long sum=0;
        long MOD=1000000007;
        Deque<Integer>stack=new ArrayDeque<>();
        for(int i=0;i<=arr.length;i++){
            int num=i==arr.length?-1:arr[i];
            while(!stack.isEmpty() && num<arr[stack.peek()]){
                int removed=stack.pop();
                int right=i;
                int left=stack.isEmpty()?-1:stack.peek();
                long lc=(long)removed-left;
                long rc=(long)right-removed;
                long contribution=arr[removed]*lc*rc; 
               sum+=contribution;
               sum=sum%MOD;
            }
            if(i<arr.length)stack.push(i);
        }
        return (int)sum;
    }
}