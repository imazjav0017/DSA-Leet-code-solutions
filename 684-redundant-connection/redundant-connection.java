class Solution {
    int findParent(int x, int[]parent){
        if(parent[x]!=x){
            parent[x]=findParent(parent[x],parent);
        }
        return parent[x];
    }
    boolean union(int a, int b, int[]parent, int[]rank){
        int pa=findParent(a,parent),pb=findParent(b,parent);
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
    public int[] findRedundantConnection(int[][] edges) {
        int n=edges.length;
        int[]parent=new int[n+1];
        int[]rank=new int[n+1];
        int[]ans=new int[2];
        for(int i=1;i<=n;i++){
            parent[i]=i;
        }
        for(int i=0;i<n;i++){
            if(!union(edges[i][0],edges[i][1],parent,rank)){
                ans[0]=edges[i][0];
                ans[1]=edges[i][1];
            }
        }
        return ans;
    }
}