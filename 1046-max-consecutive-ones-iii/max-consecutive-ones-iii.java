class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int count=0,max=0;
        int left=0,right=0;
        while(right<n){
            if(nums[right]==1)
                count++;
            while(left<=right && (right-left+1)>count+k){
                if(nums[left]==1)
                    count--;
                left++;
            }
            max=Math.max(max,right-left+1);
            right++;
        }
        return max;
    }
}