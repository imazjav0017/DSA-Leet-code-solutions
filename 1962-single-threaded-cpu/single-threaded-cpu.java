class Solution {
    class Proc{
        int id,start,time;
        Proc(int id,int start,int time){
            this.id=id;
            this.start=start;
            this.time=time;
        }
    }
    public int[] getOrder(int[][] tasks) {
        Proc[]procs=new Proc[tasks.length];
        for(int i=0;i<tasks.length;i++){
            procs[i]=new Proc(i,tasks[i][0],tasks[i][1]);
        }
        Arrays.sort(procs,(a,b)->Integer.compare(a.start,b.start));
        Queue<Proc>toDo=new ArrayDeque<>();
        for(Proc p:procs){
            toDo.offer(p);
        }
        PriorityQueue<Proc>pq=new PriorityQueue<>((a,b)->{
            if(a.time==b.time)
                return Integer.compare(a.id,b.id);
            return Integer.compare(a.time,b.time);
        });
        int time=procs[0].start;
        int[]res=new int[tasks.length];
        int idx=0;
        while(!toDo.isEmpty() || !pq.isEmpty()){
            while(!toDo.isEmpty() && toDo.peek().start<=time){
                pq.offer(toDo.poll());
            }
            if(!pq.isEmpty()){
                Proc p=pq.poll();
            res[idx++]=p.id;
            time=time+p.time;
            }
            else{
                time=toDo.peek().start;
            }
        }
        return res;
    }
}