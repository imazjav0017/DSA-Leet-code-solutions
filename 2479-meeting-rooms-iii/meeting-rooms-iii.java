class Solution {
    public int mostBooked(int n, int[][] meetings) {
        int[]count=new int[n];
        Arrays.sort(meetings,(a,b)->Integer.compare(a[0],b[0]));
        //arr[0,1]=>0->endTime, roomId
        PriorityQueue<long[]>busy=new PriorityQueue<>((a,b)->{
            if(a[0]==b[0]){
                return Long.compare(a[1],b[1]);
            }
            return Long.compare(a[0],b[0]);
        });
        PriorityQueue<Integer>freeRooms=new PriorityQueue<>();
        for(int i=0;i<n;i++){
            freeRooms.offer(i);
        }
        for(int[]meeting:meetings){
            while(!busy.isEmpty() && meeting[0]>=busy.peek()[0]){
                freeRooms.offer((int)busy.poll()[1]);
            }
            long[]nextRoom=new long[2];
            if(freeRooms.isEmpty()){
                long[]next=busy.poll();
                nextRoom[0]=next[0]+(meeting[1]-meeting[0]);
                nextRoom[1]=next[1];
            }
            else{
                nextRoom[1]=(long)freeRooms.poll();
                nextRoom[0]=(long)meeting[1];
            }
            count[(int)nextRoom[1]]++;
            busy.offer(nextRoom);
        }
        int maxRoomCount=0,maxRoom=0;
        for(int i=0;i<n;i++){
            if(count[i]>maxRoomCount){
                maxRoomCount=count[i];
                maxRoom=i;
            }
        }
        return maxRoom;
    }
}