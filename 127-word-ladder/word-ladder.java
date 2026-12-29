class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(!wordList.contains(endWord))
            return 0;
        if(!wordList.contains(beginWord))
            wordList.add(beginWord);
        int wordLen=beginWord.length();
        Map<String,List<String>>map=new HashMap<>();
        for(String word:wordList){
            char[]pattern=word.toCharArray();
            for(int i=0;i<wordLen;i++){
                char temp=pattern[i];
                pattern[i]='*';
                map.computeIfAbsent(new String(pattern),x->new ArrayList<>()).add(word);
                pattern[i]=temp;
            }
        }
        Queue<String>q=new ArrayDeque<>();
        int count=0;
        Set<String>visited=new HashSet<>();
        visited.add(beginWord);
        q.offer(beginWord);
        while(!q.isEmpty()){
           int s=q.size();
           count++;
           for(int x=0;x<s;x++){
            String word=q.poll();
            if(word.equals(endWord))
                return count;
            char[]pattern=word.toCharArray();
            for(int i=0;i<wordLen;i++){
                char temp=pattern[i];
                pattern[i]='*';
                List<String>nextWords=map.getOrDefault(new String(pattern),Collections.emptyList());
                for(String next:nextWords){
                    if(visited.add(next)){
                        q.offer(next);
                    }
                }
                pattern[i]=temp;
            }
           }
        }
        return 0;
    }
}