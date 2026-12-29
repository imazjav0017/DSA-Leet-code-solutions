class Solution {
    int[][] dirs={{0,1},{1,0},{0,-1},{-1,0}};
    void dfs(int[][]heights,int row, int col, boolean[][]visited){
        visited[row][col]=true;
        for(int[] dir:dirs){
            int nr=row+dir[0],nc=col+dir[1];
            if(nr<0 || nc<0 || nr>=heights.length || nc>=heights[0].length || visited[nr][nc] || heights[nr][nc]<heights[row][col])
                continue;
            dfs(heights,nr,nc,visited);
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m=heights.length,n=heights[0].length;
        boolean[][] pacific=new boolean[m][n];
        boolean[][] atlantic=new boolean[m][n];
        for(int col=0;col<n;col++){
            dfs(heights,0,col,pacific);
            dfs(heights,m-1,col,atlantic);
        }
        for(int row=0;row<m;row++){
            dfs(heights,row,0,pacific);
            dfs(heights,row,n-1,atlantic);
        }
        List<List<Integer>>res=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(pacific[i][j] && atlantic[i][j]){
                    List<Integer>res1=new ArrayList<>();
                    res1.add(i);
                    res1.add(j);
                    res.add(res1);
                }
            }
        }
        return res;
    }
}