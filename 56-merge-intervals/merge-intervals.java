class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]>res=new ArrayList<>();
        int startTime=intervals[0][0],endTime=intervals[0][1];
        for(int[]interval:intervals){
            if(interval[0]<=endTime){
                endTime=Math.max(endTime,interval[1]);
            }
            else{
                res.add(new int[]{startTime,endTime});
                endTime=interval[1];
                startTime=interval[0];
            }
        }
        res.add(new int[]{startTime,endTime});
        int[][]ans=new int[res.size()][2];
        int i=0;
        for(int[]x:res){
            ans[i++]=x;
        }
        return ans;
    }
}