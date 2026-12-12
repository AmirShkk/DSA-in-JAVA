class node{
    int val;
    int key;
    node prev;
    node next;
    node(int key,int val){
        this.key=key;
        this.val=val;
    }
}
class LRUCache {
    HashMap<Integer,node> hm;
    node head;node tail;
    int capacity;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        this.head=new node(-1,-1);
        this.tail=new node(-1,-1);
        this.hm=new HashMap<>();
        this.head.next=tail;
        this.tail.prev=head;
    }
    public void addAtEnd(node n){
         n.next=tail;
         n.prev=tail.prev;
         tail.prev=n;
         n.prev.next=n;
    }
    public void disconnecting(node n){
        n.next.prev=n.prev;
        n.prev.next=n.next;
    }
    
    public int get(int key) {
        if(!hm.containsKey(key)) return -1;
        node n=hm.get(key);
        //disconnecting
        disconnecting(n);
        // adding at end;
        addAtEnd(n);
        return n.val;
    }
    
    public void put(int key, int value) {
        node n=new node(key,value);
        if(hm.containsKey(key)){
        node t=hm.get(key);
         //removing
         disconnecting(t);
         // adding at end
        addAtEnd(n);
        hm.put(key,n);
        return;
        }
        else if(hm.size()==capacity){
            node t=head.next;
            head.next=t.next;
            t.next.prev=head;
            hm.remove(t.key);
        }
        hm.put(key,n);
       addAtEnd(n);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */