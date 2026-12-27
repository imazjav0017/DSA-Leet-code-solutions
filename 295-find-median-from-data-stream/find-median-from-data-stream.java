class MedianFinder {
    PriorityQueue<Integer>large;
    PriorityQueue<Integer>small;
    public MedianFinder() {
        large=new PriorityQueue<>();
        small=new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        small.offer(num);
        large.offer(small.poll());
        if(large.size()>small.size()){
            small.offer(large.poll());
        }
    }
    
    public double findMedian() {
        if(small.size()==large.size()){
            return (double)(small.peek()+large.peek())/2.0;
        }
        else{
            return (double)small.peek();
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */