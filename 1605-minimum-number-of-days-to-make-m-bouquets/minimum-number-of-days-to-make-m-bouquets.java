class Solution {
    boolean canDo(int[]arr,int m,int k, int mid){
        int b=0,flowers=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<=mid){
                flowers++;
                if(flowers==k){
                    b++;
                    flowers=0;
                    if(b==m)
                        return true;
                }
            }
            else{
                flowers=0;
            }
        }
        return false;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        int left=1,max=bloomDay[0];
        if((long)m*k>bloomDay.length)
            return -1;
        for(int b:bloomDay){
            max=Math.max(max,b);
        }
        int right=max;
        while(left<right){
            int mid=left+(right-left)/2;
            if(canDo(bloomDay,m,k,mid))
                right=mid;
            else left=mid+1;
        }
        return left;
    }
}