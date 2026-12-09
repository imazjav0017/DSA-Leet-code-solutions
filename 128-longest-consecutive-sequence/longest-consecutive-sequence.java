class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer>set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int max=0;
        for(int num:set){
            if(set.contains(num-1))
                continue;
            int len=1,curr=num;
            while(set.contains(curr+1)){
                len++;
                curr++;
            }
            max=Math.max(len,max);
        }
        return max;
    }
}