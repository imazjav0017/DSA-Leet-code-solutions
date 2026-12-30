class Solution {
    int findParent(int[]parent,int x){
        if(x!=parent[x]){
            parent[x]=findParent(parent,parent[x]);
        }
        return parent[x];
    }
    boolean union(int a, int b, int[]parent, int[]rank){
        int pa=findParent(parent,a),pb=findParent(parent,b);
        if(pa==pb)
            return false;
        if(rank[pa]<rank[pb]){
            parent[pa]=pb;
        }
        else if(rank[pa]>rank[pb]){
            parent[pb]=pa;
        }
        else{
            parent[pb]=pa;
            rank[pa]++;
        }
        return true;
    }
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
       int[]parent=new int[n];
       int[]rank=new int[n];
       for(int i=0;i<n;i++){
        parent[i]=i;
       }
       int count=n;
       for(int i=0;i<n;i++){
        for(int j=i;j<n;j++){
            if(isConnected[i][j]==1 && union(i,j,parent,rank))
                count--;
        }
       }
       return count;
    }
}