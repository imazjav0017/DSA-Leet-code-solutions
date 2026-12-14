class Solution {
    public String minWindow(String s, String t) {
        int n1=s.length();
        int n2=t.length();
        if(n2>n1)
            return "";
        Map<Character,Integer>count=new HashMap<>();
        Map<Character,Integer>window=new HashMap<>();
        int have=0,need=0;
        for(int i=0;i<n2;i++){
            char ch=t.charAt(i);
            count.put(ch,count.getOrDefault(ch,0)+1);
        }
        need=count.size();
        int left=0,right=0,min=Integer.MAX_VALUE, minStart=-1;
        while(right<n1){
            char ch=s.charAt(right);
            window.put(ch,window.getOrDefault(ch,0)+1);
            int charCount=window.get(ch);
            if(count.containsKey(ch) && count.get(ch)==charCount){
                have++;
            }
            while(left<=right && have==need){
                if(min>right-left+1){
                    min=right-left+1;
                    minStart=left;
                }
                char chLeft=s.charAt(left);
                window.put(chLeft,window.get(chLeft)-1);
                if(count.containsKey(chLeft) && count.get(chLeft)>window.get(chLeft)){
                    have--;
                }
                left++;
            }
            right++;
        }
        return minStart==-1?"": s.substring(minStart,minStart+min);
    }
}