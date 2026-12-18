class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][]cars=new int[position.length][2];
        int n=position.length;
        for(int i=0;i<n;i++){
            cars[i][0]=position[i];
            cars[i][1]=speed[i];
        }
        Arrays.sort(cars,(a,b)->Integer.compare(b[0],a[0]));
        double prevTime=0.0;
        int fleet=0;
        for(int i=0;i<n;i++){
            int dist=target-cars[i][0];
            double time=(double)dist/cars[i][1];
            if(time>prevTime){
                fleet++;
                prevTime=time;
            }
        }
        return fleet;
    }
}