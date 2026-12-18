class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer>stack=new ArrayDeque<>();
        int max=0;
        int n=heights.length;
        for(int i=0;i<=n;i++){
            int h=i==n?-1:heights[i];
            while(!stack.isEmpty() && heights[stack.peek()]>h){
                int idx=stack.pop();
                int prev=stack.isEmpty()?-1:stack.peek();
                int area=heights[idx]*(i-prev-1);
                max=Math.max(max,area);
            }
            stack.push(i);
        }
        return max;
    }
}