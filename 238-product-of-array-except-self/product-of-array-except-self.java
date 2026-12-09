class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[]ans=new int[n];
        int pref=1;
        for(int i=0;i<n;i++){
            ans[i]=pref;
            pref=pref*nums[i];
        }
        int suff=1;
        for(int i=n-1;i>=0;i--){
            ans[i]=ans[i]*suff;
            suff=suff*nums[i];
        }
        return ans;
    }
}