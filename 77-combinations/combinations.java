class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>>res=new ArrayList<>();
        backtrack(n,res,new ArrayList<>(),k,1);
        return res;
    }
    void backtrack(int n, List<List<Integer>>res, List<Integer>current, int k, int start){
        if(current.size()==k){
            res.add(new ArrayList<>(current));
            return;
        }
        for(int i=start;i<=n;i++){
            current.add(i);
            backtrack(n,res,current,k,i+1);
            current.remove(current.size()-1);
        }
    }
}