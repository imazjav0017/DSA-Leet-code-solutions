class Solution {
    boolean dfs(int node, int[][]graph,boolean[]onPath,boolean[]unsafe,boolean[]safe){
        if(onPath[node])
            return false;
        if(unsafe[node])
            return false;
        if(safe[node])
            return true;
        onPath[node]=true;
        for(int nei:graph[node]){
            if(!dfs(nei,graph,onPath,unsafe,safe)){
                onPath[nei]=false;
                unsafe[nei]=true;
                return false;
            }
        }
        onPath[node]=false;
        safe[node]=true;
        return true;
    }
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n=graph.length;
        boolean[]onPath=new boolean[n];
        boolean[]unsafe=new boolean[n];
        boolean[]safe=new boolean[n];
        List<Integer>res=new ArrayList<>();
        for(int node=0;node<n;node++){
            if(dfs(node,graph,onPath,unsafe,safe)){
                res.add(node);
            }
        }
        return res;
    }
}