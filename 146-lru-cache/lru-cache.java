class Node{
    int val,key;
    Node next;
    Node prev;
    Node(int key, int val){
        this.key=key;
        this.val=val;
    }
}
class LRUCache {
    int capacity;
    Node left,right;
    Map<Integer,Node>map;
    public LRUCache(int capacity) {
        map=new HashMap<>();
        this.capacity=capacity;
        left=new Node(0,0);
        right=new Node(0,0);
        left.next=right;
        right.prev=left;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node node=map.get(key);
            remove(node);
            insert(node);
            return node.val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node=map.get(key);
            node.val=value;
            remove(node);
            insert(node);
        }
        else{
            Node node=new Node(key,value);
        map.put(key,node);
        insert(node);
        if(map.size()>capacity){
            Node lru=left.next;
            map.remove(lru.key);
            remove(lru);
        }
        }
    }
    void remove(Node node){
        Node prev=node.prev;
        Node next=node.next;
        prev.next=next;
        next.prev=prev;
    }
    void insert(Node node){
        Node prev=right.prev;
        prev.next=node;
        node.next=right;
        node.prev=prev;
        right.prev=node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */