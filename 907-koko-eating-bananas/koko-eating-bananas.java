class Solution {
    boolean canDo(int[]piles,int mid,int h){
        int hours=0;
        for(int p:piles){
            hours+=p/mid;
            if(p%mid!=0)
                hours++;
            if(hours>h)
                return false;
        }
        return true;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int right=0;
        int left=1;
        for(int p:piles){
            right=Math.max(right,p);
        }
        while(left<right){
            int mid=left+(right-left)/2;
            if(canDo(piles,mid,h)){
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
}