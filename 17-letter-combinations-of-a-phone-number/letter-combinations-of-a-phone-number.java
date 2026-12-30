class Solution {
    String[]map={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String>res=new ArrayList<>();
        backtrack(digits,res,new StringBuilder(),0);
        return res;
    }
    void backtrack(String digits,List<String>res,StringBuilder sb,int start){
        if(start==digits.length()){
            res.add(sb.toString());
            return;
        }
        char[]chars=map[digits.charAt(start)-'0'].toCharArray();
        for(char c:chars){
            sb.append(c);
            backtrack(digits,res,sb,start+1);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}