class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int left=0,right=0;
        int max=0;
        Set<Character>set=new HashSet<>();
        while(right<n){
            char ch=s.charAt(right);
            while(left<right && right<n && set.contains(ch)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(ch);
            max=Math.max(max,right-left+1);
            right++;
        }
        return max;
    }
}