class Solution {
    int[][]dirs={{0,1},{1,0},{0,-1},{-1,0}};
    void dfs(char[][]grid,int row, int col, int m, int n, boolean[][]visited){
        visited[row][col]=true;
        for(int[]dir:dirs){
            int nr=dir[0]+row,nc=dir[1]+col;
            if(nr<0 || nc<0 || nr>=m || nc>=n || grid[nr][nc]=='0' || visited[nr][nc])
                continue;
            dfs(grid,nr,nc,m,n,visited);
        }
        return;
    }
    public int numIslands(char[][] grid) {
        int m=grid.length,n=grid[0].length;
        int islands=0;
        boolean[][]visited=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && !visited[i][j]){
                    islands++;
                    dfs(grid,i,j,m,n,visited);
                }
            }
        }
        return islands;
    }
}