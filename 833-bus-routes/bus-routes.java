class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if(source==target)
            return 0;
        Map<Integer,List<Integer>>graph=new HashMap<>();
        for(int i=0;i<routes.length;i++){
            for(int stop:routes[i]){
                graph.computeIfAbsent(stop,x->new ArrayList<>()).add(i);
            }
        }
        Queue<Integer>q=new ArrayDeque<>();
        Set<Integer>visitedStops=new HashSet<>();
        boolean[]visitedBus=new boolean[routes.length];
        q.offer(source);
        visitedStops.add(source);
        int buses=0;
        while(!q.isEmpty()){
            buses++;
            int s=q.size();
            for(int i=0;i<s;i++){
                int stop=q.poll();
                for(int bus:graph.getOrDefault(stop,Collections.emptyList())){
                    if(visitedBus[bus])
                        continue;
                    visitedBus[bus]=true;
                    for(int next:routes[bus]){
                        if(next==target){
                            return buses;
                        }
                        if(visitedStops.add(next)){
                            q.offer(next);
                        }
                    }
                }
            }
        }
        return -1;
    }
}