class Solution {
    public int orangesRotting(int[][] grid) {
        int fresh=0;
        int m=grid.length,n=grid[0].length;
        Queue<int[]>q=new ArrayDeque<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1)
                    fresh++;
                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                }
            }
        }
        int min=0;
        int[][]dirs=new int[][]{{0,1},{1,0},{0,-1},{-1,0}};
        while(!q.isEmpty() && fresh>0){
            int s=q.size();
            for(int i=0;i<s;i++){
                int[]rotten=q.poll();
                for(int[]dir:dirs){
                    int nr=rotten[0]+dir[0],nc=rotten[1]+dir[1];
                    if(nr<0 || nc<0 || nr>=m || nc>=n || grid[nr][nc]!=1)
                        continue;
                    grid[nr][nc]=2;
                    q.offer(new int[]{nr,nc});
                    fresh--;
                }
            }
            min++;
        }
        return fresh>0?-1:min;
    }
}