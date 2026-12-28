class Solution {
    class Edge{
        String node;
        double weight;
        Edge(String node,double weight){
            this.node=node;
            this.weight=weight;
        }
    }
    double dfs(Map<String,List<Edge>> graph,String src,String dest, Set<String>visited, double prod){
        if(src.equals(dest))
            return prod;
        visited.add(src);
        for(Edge e:graph.get(src)){
            if(visited.contains(e.node))
                continue;
            double res=dfs(graph,e.node,dest,visited,prod*e.weight);
            if(res!=-1.0)
                return res;
        }
        return -1.0;
    }
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String,List<Edge>>graph=new HashMap<>();
        int n=equations.size();
        for(int i=0;i<n;i++){
            List<String>eq=equations.get(i);
            String a=eq.get(0),b=eq.get(1);
            double value=values[i];
            graph.computeIfAbsent(a,x->new ArrayList<>()).add(new Edge(b,value));
            graph.computeIfAbsent(b,x->new ArrayList<>()).add(new Edge(a,1.0/value));
        }
        double[]res=new double[queries.size()];
        for(int i=0;i<queries.size();i++){
            String src=queries.get(i).get(0),dest=queries.get(i).get(1);
            if(!graph.containsKey(src) || !graph.containsKey(dest)){
                res[i]=-1.0;
                continue;
            }
            else{
                Set<String>visited=new HashSet<>();
                res[i]=dfs(graph,src,dest,visited,1.0);
            }
        }
        return res;
    }
}