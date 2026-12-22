class Solution {
    boolean canShip(int[]weights,int days, int mid){
        int numDays=1;
        int capacity=mid;
        for(int w: weights){
            if(capacity>=w){
                capacity-=w;
            }
            else{
                numDays+=1;
                capacity=mid-w;
            }
            if(numDays>days){
                return false;
            }
        }
        return true;
    }
    public int shipWithinDays(int[] weights, int days) {
        int max=weights[0],sum=0;
        for(int w:weights){
            max=Math.max(max,w);
            sum+=w;
        }
        int left=max,right=sum;
        while(left<right){
            int mid=left+(right-left)/2;
            if(canShip(weights,days,mid))
                right=mid;
            else{
                left=mid+1;
            }
        }
        return left;
    }
}