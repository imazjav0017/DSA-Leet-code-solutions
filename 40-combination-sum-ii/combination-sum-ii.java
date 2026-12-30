class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>>res=new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates,target,res,new ArrayList<>(),0);
        return res;
    }
    void backtrack(int[]nums,int remaining,List<List<Integer>>res,List<Integer>current,int start){
        if(remaining==0){
            res.add(new ArrayList<>(current));
            return;
        }
        if(remaining<0) return;
        for(int i=start;i<nums.length;i++){
            if(i>start && nums[i]==nums[i-1])continue;
            current.add(nums[i]);
            remaining-=nums[i];
            backtrack(nums,remaining,res,current,i+1);
            remaining+=nums[i];
            current.remove(current.size()-1);
        }
    }
}