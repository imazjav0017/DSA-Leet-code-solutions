class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>>res=new ArrayList<>();
        backtrack(nums,new ArrayList<>(),res,0);
        return res;
    }
    void backtrack(int[]nums,List<Integer>path,List<List<Integer>>res,int index){
        res.add(new ArrayList<>(path));
        for(int i=index;i<nums.length;i++){
            path.add(nums[i]);
            backtrack(nums,path,res,i+1);
            path.remove(path.size()-1);
        }
    }
}