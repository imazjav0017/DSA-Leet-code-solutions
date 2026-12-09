class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>>map=new HashMap<>();
        for(String s:strs){
            char[]chars=s.toCharArray();
            Arrays.sort(chars);
            String sorted=new String(chars);
            List<String>anagrams=map.getOrDefault(sorted,new ArrayList<>());
            anagrams.add(s);
            map.put(sorted,anagrams);
        }
        List<List<String>>res=new ArrayList<>();
        for(String s:map.keySet()){
            res.add(map.get(s));
        }
        return res;
    }
}