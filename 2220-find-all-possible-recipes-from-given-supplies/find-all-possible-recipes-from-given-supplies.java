class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        Map<String,List<String>>graph=new HashMap<>();
        Map<String,Integer>indegree=new HashMap<>();
        int n=recipes.length;
        for(int i=0;i<n;i++){
            String recipe=recipes[i];
            List<String>ings=ingredients.get(i);
            for(String s:ings){
                List<String>recs=graph.getOrDefault(s,new ArrayList<>());
                recs.add(recipe);
                graph.put(s,recs);
            }
            indegree.put(recipe,ings.size());
        }
        Queue<String>q=new ArrayDeque<>();
        for(String s: supplies){
            q.offer(s);
        }
        List<String>res=new ArrayList<>();
        while(!q.isEmpty()){
            String ready=q.poll();
            if(indegree.containsKey(ready)){
                res.add(ready);
            }
            List<String>recs=graph.getOrDefault(ready,new ArrayList<>());
            for(String s:recs){
                indegree.put(s,indegree.get(s)-1);
                if(indegree.get(s)==0){
                    q.offer(s);
                }
            }
        }
        return res;
    }
}