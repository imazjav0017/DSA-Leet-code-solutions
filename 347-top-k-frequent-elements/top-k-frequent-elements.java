class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer>freqMap=new HashMap<>();
        for(int num:nums){
            freqMap.put(num,freqMap.getOrDefault(num,0)+1);
        }
        PriorityQueue<Integer>pq=new PriorityQueue<>((a,b)->Integer.compare(freqMap.get(a),freqMap.get(b)));
        for(int num:freqMap.keySet()){
            pq.offer(num);
            if(pq.size()>k)
                pq.poll();
        }
        int[]res=new int[k];
        int i=0;
        while(!pq.isEmpty()){
            res[i++]=pq.poll();
        }
        return res;
    }
}