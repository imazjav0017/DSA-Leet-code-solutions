class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]>res=new ArrayList<>();
        int n=intervals.length;
        int i=0;
       while(i<n && newInterval[0]>intervals[i][1]){
        res.add(intervals[i]);
        i++;
       }
       while(i<n && intervals[i][0]<=newInterval[1]){
        newInterval[0]=Math.min(newInterval[0],intervals[i][0]);
        newInterval[1]=Math.max(newInterval[1],intervals[i][1]);
        i++;
       }
       res.add(newInterval);
       while(i<n){
        res.add(intervals[i]);
        i++;
       }
        int[][]ans=new int[res.size()][2];
        int idx=0;
        for(int[]x:res){
            ans[idx++]=x;
        }
        return ans;
    }
}