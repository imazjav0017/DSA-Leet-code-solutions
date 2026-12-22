class Solution {
    public int findMaxLength(int[] nums) {
        int n=nums.length;
        Map<Integer,Integer>map=new HashMap<>();
        map.put(0,-1);
        int balance=0;
        int maxLen=0;
        for(int i=0;i<n;i++){
            balance+=nums[i]==0?-1:1;
            if(map.containsKey(balance)){
                maxLen=Math.max(maxLen,i-map.get(balance));
            }
            else{
                map.put(balance,i);
            }
        }
        return maxLen;

    }
}