class Solution {
    class Task{
        char id;
        int count;
        int nextInterval;
        Task(char id, int count,int nextInterval){
            this.id=id;
            this.count=count;
            this.nextInterval=nextInterval;
        }
    }
    public int leastInterval(char[] tasks, int n) {
        Map<Character,Integer>map=new HashMap<>();
        for(char c: tasks){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        PriorityQueue<Task>pq=new PriorityQueue<>((a,b)->Integer.compare(b.count,a.count));
        for(char c:map.keySet()){
            pq.offer(new Task(c,map.get(c),0));
        }
        int interval=0;
        Queue<Task>q=new ArrayDeque<>();
        while(!q.isEmpty() || !pq.isEmpty()){
            interval++;
            if(!q.isEmpty() && q.peek().nextInterval<=interval){
                pq.offer(q.poll());
            }
            if(pq.isEmpty()){
                Task nextTask=q.poll();
                interval=nextTask.nextInterval;
                pq.offer(new Task(nextTask.id,nextTask.count,0));
            }
            Task nextTask=pq.poll();
            nextTask.count-=1;
            nextTask.nextInterval=interval+n+1;
            if(nextTask.count>0){
                q.offer(nextTask);
            }
        }
        return interval;
    }
}